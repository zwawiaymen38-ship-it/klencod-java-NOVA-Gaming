<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
  <title>NOVA Gaming - Free Fire Companion</title>
  <link href="https://fonts.googleapis.com/css2?family=Cairo:wght@400;600;700;800;900&display=swap" rel="stylesheet">
  <style>
    :root {
      --bg-dark: #110508;
      --accent-orange: #ff5e28;
      --accent-gold: #ffbe3b;
      --accent-blue: #2d8cff;
      --accent-purple: #6f42c1;
      --card-bg: rgba(255, 255, 255, 0.96);
      --text-main: #1a1f2c;
      --text-muted: #64748b;
    }

    * {
      box-sizing: border-box;
      margin: 0;
      padding: 0;
      font-family: 'Cairo', system-ui, -apple-system, sans-serif;
      -webkit-tap-highlight-color: transparent;
    }

    body {
      min-height: 100vh;
      color: #fff;
      background:
        radial-gradient(circle at 15% 10%, rgba(190, 20, 20, 0.55), transparent 45%),
        radial-gradient(circle at 85% 20%, rgba(25, 65, 165, 0.55), transparent 45%),
        radial-gradient(circle at 50% 95%, rgba(180, 120, 10, 0.45), transparent 50%),
        #0b0c12;
      background-attachment: fixed;
      overflow-x: hidden;
    }

    .app-container {
      max-width: 480px;
      margin: 0 auto;
      min-height: 100vh;
      position: relative;
      padding: 14px 14px 105px;
    }

    /* Splash Screen */
    #splash-screen {
      min-height: 100vh;
      max-width: 480px;
      margin: 0 auto;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      padding: 28px 22px;
      text-align: center;
      background:
        radial-gradient(circle at 50% 35%, rgba(220, 40, 20, 0.35), transparent 55%),
        radial-gradient(circle at 50% 80%, rgba(255, 160, 0, 0.12), transparent 50%),
        #120608;
    }

    .logo-badge {
      width: 118px;
      height: 118px;
      border-radius: 26px;
      background: linear-gradient(145deg, #2a0a0a, #0d0d14);
      border: 2px solid rgba(255, 190, 59, 0.65);
      box-shadow: 0 0 35px rgba(255, 80, 30, 0.45), inset 0 0 20px rgba(255, 190, 59, 0.2);
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      margin-bottom: 20px;
      position: relative;
    }

    .logo-badge svg {
      width: 62px;
      height: 62px;
      filter: drop-shadow(0 4px 10px rgba(255, 94, 40, 0.5));
    }

    .splash-title {
      font-size: 2.2rem;
      font-weight: 900;
      letter-spacing: 1px;
      background: linear-gradient(90deg, #ff7b29, #ffd166);
      -webkit-background-clip: text;
      -webkit-text-fill-color: transparent;
      text-shadow: 0 0 24px rgba(255, 120, 30, 0.35);
      margin-bottom: 4px;
    }

    .splash-sub {
      color: #cbd5e1;
      font-size: 0.95rem;
      margin-bottom: 28px;
      font-weight: 600;
    }

    .splash-input {
      width: 100%;
      background: rgba(15, 10, 12, 0.8);
      border: 1.8px solid #ffbe3b;
      color: #fff;
      border-radius: 16px;
      padding: 14px 16px;
      font-size: 1.05rem;
      font-weight: 700;
      text-align: center;
      outline: none;
      margin-bottom: 16px;
      box-shadow: 0 0 18px rgba(255, 190, 59, 0.15);
    }

    .btn-fire {
      width: 100%;
      border: none;
      border-radius: 22px;
      padding: 15px;
      font-size: 1.15rem;
      font-weight: 800;
      color: #fff;
      cursor: pointer;
      background: linear-gradient(90deg, #ff4b3a, #ff9f1c);
      box-shadow: 0 8px 25px rgba(255, 94, 40, 0.45);
      transition: transform 0.15s ease;
    }

    .btn-fire:active {
      transform: scale(0.97);
    }

    /* Header Banner */
    .top-banner {
      background: rgba(255, 255, 255, 0.94);
      border-radius: 22px;
      padding: 12px 16px;
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin-bottom: 18px;
      box-shadow: 0 10px 25px rgba(0, 0, 0, 0.25);
    }

    .banner-text h2 {
      color: #111827;
      font-size: 1.25rem;
      font-weight: 900;
      line-height: 1.1;
    }

    .banner-text p {
      color: #64748b;
      font-size: 0.72rem;
      font-weight: 700;
      letter-spacing: 0.6px;
      margin-top: 2px;
    }

    .banner-icon {
      width: 48px;
      height: 48px;
      border-radius: 14px;
      background: linear-gradient(135deg, #2b0909, #101827);
      border: 1.5px solid #ffbe3b;
      display: flex;
      align-items: center;
      justify-content: center;
    }

    /* Views & Sections */
    .view {
      display: none;
      animation: fadeIn 0.22s ease;
    }

    .view.active {
      display: block;
    }

    @keyframes fadeIn {
      from { opacity: 0; transform: translateY(6px); }
      to { opacity: 1; transform: translateY(0); }
    }

    .section-title {
      font-size: 1.25rem;
      font-weight: 800;
      margin: 10px 4px 12px;
      display: flex;
      align-items: center;
      justify-content: space-between;
    }

    /* Home Grid */
    .tools-grid {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 12px;
      margin-bottom: 16px;
    }

    .tool-card {
      background: var(--card-bg);
      color: var(--text-main);
      border-radius: 22px;
      padding: 18px 14px;
      text-align: right;
      cursor: pointer;
      box-shadow: 0 8px 20px rgba(0, 0, 0, 0.22);
      transition: transform 0.15s ease;
    }

    .tool-card:active {
      transform: scale(0.96);
    }

    .tool-emoji {
      width: 48px;
      height: 48px;
      border-radius: 14px;
      background: #eff6ff;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 1.55rem;
      margin-bottom: 10px;
    }

    .tool-card h3 {
      color: #0284c7;
      font-size: 1.02rem;
      font-weight: 800;
      margin-bottom: 4px;
    }

    .tool-card p {
      color: var(--text-muted);
      font-size: 0.78rem;
      line-height: 1.35;
      font-weight: 600;
    }

    /* Cards & Forms */
    .white-card {
      background: var(--card-bg);
      color: var(--text-main);
      border-radius: 24px;
      padding: 18px 16px;
      margin-bottom: 14px;
      box-shadow: 0 10px 25px rgba(0, 0, 0, 0.25);
    }

    .detect-box {
      background: #fff8e6;
      border: 1.5px solid #fcd34d;
      border-radius: 18px;
      padding: 12px 14px;
      margin-bottom: 16px;
      color: #78350f;
    }

    .detect-box .dev-name {
      font-weight: 900;
      font-size: 1rem;
      color: #111827;
      margin-bottom: 2px;
    }

    .detect-box .dev-meta {
      font-size: 0.8rem;
      font-weight: 700;
      color: #92400e;
    }

    .form-group {
      margin-bottom: 13px;
    }

    .form-group label {
      display: block;
      font-size: 0.9rem;
      font-weight: 800;
      color: #334155;
      margin-bottom: 6px;
    }

    .form-control {
      width: 100%;
      padding: 12px 14px;
      border-radius: 14px;
      border: 1.5px solid #e2e8f0;
      background: #f8fafc;
      color: #0f172a;
      font-size: 0.95rem;
      font-weight: 700;
      outline: none;
    }

    .form-control:focus {
      border-color: #2d8cff;
      background: #fff;
    }

    .btn-gradient {
      width: 100%;
      border: none;
      border-radius: 16px;
      padding: 13px;
      font-size: 1rem;
      font-weight: 800;
      color: #fff;
      cursor: pointer;
      background: linear-gradient(90deg, #1d8cf8, #6f42c1);
      box-shadow: 0 6px 18px rgba(45, 140, 255, 0.35);
      margin-top: 6px;
    }

    .btn-gradient:active {
      transform: scale(0.98);
    }

    /* Results Grid */
    .results-grid {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 10px;
      margin: 12px 0 16px;
    }

    .res-box {
      background: #f1f5f9;
      border-radius: 16px;
      padding: 12px;
      text-align: center;
      border: 1px solid #e2e8f0;
    }

    .res-box .res-label {
      font-size: 0.8rem;
      color: #64748b;
      font-weight: 700;
      margin-bottom: 4px;
    }

    .res-box .res-val {
      font-size: 1.35rem;
      font-weight: 900;
      color: #0284c7;
    }

    .slider-row {
      margin-bottom: 14px;
    }

    .slider-head {
      display: flex;
      justify-content: space-between;
      font-size: 0.9rem;
      font-weight: 800;
      color: #1e293b;
      margin-bottom: 6px;
    }

    input[type="range"] {
      width: 100%;
      accent-color: #2d8cff;
    }

    .dpi-result-box {
      background: #f0f9ff;
      border: 1.5px solid #bae6fd;
      border-radius: 18px;
      padding: 16px;
      text-align: center;
      margin-top: 14px;
    }

    .dpi-result-box .dpi-num {
      font-size: 2.2rem;
      font-weight: 900;
      color: #0284c7;
      line-height: 1.1;
    }

    .dpi-result-box .dpi-range {
      font-size: 0.92rem;
      font-weight: 700;
      color: #475569;
      margin-top: 4px;
    }

    .note-text {
      font-size: 0.78rem;
      color: #64748b;
      line-height: 1.55;
      margin-top: 12px;
      font-weight: 600;
    }

    /* Social Buttons */
    .social-btn {
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 10px;
      width: 100%;
      padding: 13px;
      border-radius: 16px;
      color: #fff;
      font-size: 0.98rem;
      font-weight: 800;
      text-decoration: none;
      margin-bottom: 10px;
      border: none;
      cursor: pointer;
    }

    .social-tiktok {
      background: linear-gradient(90deg, #000000, #1f2937);
      border: 1px solid #374151;
    }

    .social-youtube {
      background: linear-gradient(90deg, #ff0000, #dc2626);
    }

    .social-telegram {
      background: linear-gradient(90deg, #0088cc, #229ed9);
    }

    /* Tips */
    .tip-item {
      background: #f8fafc;
      border-right: 4px solid #ff5e28;
      border-radius: 12px;
      padding: 12px;
      margin-bottom: 10px;
    }

    .tip-item h4 {
      color: #0f172a;
      font-size: 0.95rem;
      font-weight: 800;
      margin-bottom: 4px;
    }

    .tip-item p {
      color: #475569;
      font-size: 0.82rem;
      line-height: 1.5;
      font-weight: 600;
    }

    /* Floating Bottom Nav */
    .bottom-nav {
      position: fixed;
      bottom: 14px;
      left: 50%;
      transform: translateX(-50%);
      width: calc(100% - 28px);
      max-width: 452px;
      background: rgba(255, 255, 255, 0.97);
      border-radius: 26px;
      padding: 7px 8px;
      display: flex;
      justify-content: space-between;
      box-shadow: 0 12px 30px rgba(0, 0, 0, 0.45);
      z-index: 100;
    }

    .nav-btn {
      flex: 1;
      border: none;
      background: transparent;
      border-radius: 18px;
      padding: 7px 4px;
      display: flex;
      flex-direction: column;
      align-items: center;
      gap: 2px;
      cursor: pointer;
      color: #64748b;
      font-weight: 700;
      font-size: 0.72rem;
    }

    .nav-btn .ico {
      font-size: 1.25rem;
    }

    .nav-btn.active {
      background: #e8f1ff;
      color: #0284c7;
    }

    /* Toast */
    #toast {
      position: fixed;
      top: 18px;
      left: 50%;
      transform: translateX(-50%);
      background: #0f172a;
      color: #fff;
      padding: 10px 18px;
      border-radius: 14px;
      font-size: 0.88rem;
      font-weight: 700;
      display: none;
      z-index: 200;
      box-shadow: 0 8px 20px rgba(0,0,0,0.4);
      border: 1px solid #ffbe3b;
    }

    .hidden {
      display: none !important;
    }
  </style>
</head>
<body>

  <div id="toast">تم الحفظ بنجاح ✅</div>

  <!-- Splash Screen -->
  <section id="splash-screen">
    <div class="logo-badge">
      <svg viewBox="0 0 64 64" fill="none">
        <path d="M32 6L52 18V46L32 58L12 46V18L32 6Z" stroke="#ffbe3b" stroke-width="3" fill="rgba(255,94,40,0.18)"/>
        <path d="M22 44V20L42 44V20" stroke="#fff" stroke-width="4.5" stroke-linecap="round" stroke-linejoin="round"/>
        <circle cx="32" cy="12" r="2.5" fill="#ff5e28"/>
      </svg>
    </div>
    <h1 class="splash-title">NOVA Gaming</h1>
    <p class="splash-sub">حساسية • DPI • زر الإطلاق</p>

    <input id="splash-name" class="splash-input" type="text" placeholder="اكتب اسمك في اللعبة" value="༺Zwawi23༻" />
    <button class="btn-fire" onclick="enterApp()">ادخل للأسطورة 🔥</button>
  </section>

  <!-- Main App -->
  <div id="main-app" class="app-container hidden">

    <!-- Top Banner -->
    <div class="top-banner">
      <div class="banner-text">
        <h2>NOVA Gaming</h2>
        <p>FREE FIRE COMPANION</p>
      </div>
      <div class="banner-icon">
        <svg width="26" height="26" viewBox="0 0 64 64" fill="none">
          <path d="M22 46V18L42 46V18" stroke="#ffbe3b" stroke-width="6" stroke-linecap="round" stroke-linejoin="round"/>
        </svg>
      </div>
    </div>

    <!-- Home View -->
    <div id="view-home" class="view active">
      <h3 class="section-title">أدوات التطبيق</h3>
      <div class="tools-grid">
        <div class="tool-card" onclick="switchTab('sens')">
          <div class="tool-emoji">🎯</div>
          <h3>مولّد الحساسية</h3>
          <p>إعدادات حسب نوع هاتفك وأسلوب لعبك</p>
        </div>
        <div class="tool-card" onclick="switchTab('dpi')">
          <div class="tool-emoji">📱</div>
          <h3>حاسبة DPI</h3>
          <p>اقتراح قيمة مناسبة وآمنة لجهازك</p>
        </div>
        <div class="tool-card" onclick="switchTab('tips')">
          <div class="tool-emoji">🔥</div>
          <h3>أسرار الهيدشوت</h3>
          <p>نصائح لتحسين التصويب وسحب الزر</p>
        </div>
        <div class="tool-card" onclick="switchTab('profile')">
          <div class="tool-emoji">👑</div>
          <h3>حسابي</h3>
          <p>اسمك وقنواتنا الرسمية</p>
        </div>
      </div>

      <h3 class="section-title">معلومة مهمة</h3>
      <div class="white-card">
        <p style="font-size: 0.9rem; line-height: 1.65; font-weight: 600; color: #334155;">
          مرحباً يا <strong id="home-player-name" style="color:#0284c7;">༺Zwawi23༻</strong>!
          هذا التطبيق يعطيك قيماً مبدئية مبنية على فئة جهازك. بعد تطبيقها في Free Fire، يمكنك رفع أو خفض أي قيمة بـ <strong>5 إلى 10 نقاط</strong> حتى تناسب سرعة لمسك.
        </p>
      </div>
    </div>

    <!-- Sensitivity View -->
    <div id="view-sens" class="view">
      <h3 class="section-title">🎯 مولّد الحساسية <span style="font-size:0.8rem; color:#fde047;">حسب الجهاز</span></h3>
      <div class="white-card">
        <div class="detect-box">
          <div class="dev-name" id="detected-model">جاري فحص الجهاز...</div>
          <div class="dev-meta" id="detected-meta">الأداء المكتشف: جاري التقدير...</div>
          <div style="font-size:0.76rem; margin-top:4px; color:#78350f;">غيّر أي خانة يدوياً إلا بغيتي.</div>
        </div>

        <div class="form-group">
          <label>الشركة المصنعة</label>
          <select id="phone-brand" class="form-control">
            <option value="Samsung">Samsung</option>
            <option value="Xiaomi">Xiaomi</option>
            <option value="Redmi">Redmi</option>
            <option value="Poco">Poco</option>
            <option value="Realme">Realme</option>
            <option value="Oppo">Oppo</option>
            <option value="Vivo">Vivo</option>
            <option value="Infinix">Infinix</option>
            <option value="Tecno">Tecno</option>
            <option value="Huawei">Huawei</option>
            <option value="Honor">Honor</option>
            <option value="أخرى" selected>أخرى</option>
          </select>
        </div>

        <div class="form-group">
          <label>موديل الهاتف</label>
          <input id="phone-model" class="form-control" type="text" placeholder="مثال: Redmi 9A / Infinix Smart 8" />
        </div>

        <div class="form-group">
          <label>أداء الهاتف</label>
          <select id="phone-tier" class="form-control">
            <option value="low">ضعيف (2 - 3GB RAM)</option>
            <option value="mid">متوسط (4 - 6GB RAM)</option>
            <option value="high">قوي (8GB+ / 90-120Hz)</option>
          </select>
        </div>

        <div class="form-group">
          <label>أسلوب اللعب</label>
          <select id="play-style" class="form-control">
            <option value="headshot">هيدشوت (One-Tap)</option>
            <option value="rush">راش (اشتباك قريب)</option>
            <option value="balanced">متوازن</option>
            <option value="sniper">قناص</option>
          </select>
        </div>

        <button class="btn-gradient" onclick="generateSens()">توليد الحساسية ⚡</button>
      </div>

      <div class="white-card">
        <div style="display:flex; justify-content:space-between; align-items:center;">
          <h3 style="font-size:1.05rem; font-weight:800;">نتائج الإعدادات</h3>
          <span id="gen-status" style="font-size:0.78rem; color:#64748b; font-weight:700;">لم يتم التوليد بعد</span>
        </div>

        <div class="results-grid">
          <div class="res-box"><div class="res-label">عام</div><div class="res-val" id="val-general">—</div></div>
          <div class="res-box"><div class="res-label">النقطة الحمراء</div><div class="res-val" id="val-red">—</div></div>
          <div class="res-box"><div class="res-label">منظار 2X</div><div class="res-val" id="val-2x">—</div></div>
          <div class="res-box"><div class="res-label">منظار 4X</div><div class="res-val" id="val-4x">—</div></div>
          <div class="res-box"><div class="res-label">القناصة</div><div class="res-val" id="val-sniper">—</div></div>
          <div class="res-box"><div class="res-label">النظرة الحرة</div><div class="res-val" id="val-free">—</div></div>
        </div>

        <div class="slider-row">
          <div class="slider-head">
            <span>حجم زر إطلاق النار</span>
            <span id="fire-btn-val" style="color:#0284c7;">50%</span>
          </div>
          <input id="fire-btn-slider" type="range" min="35" max="75" value="50" oninput="document.getElementById('fire-btn-val').textContent=this.value+'%'">
        </div>

        <div class="slider-row">
          <div class="slider-head">
            <span>DPI المقترح (اختياري)</span>
            <span id="sens-dpi-val" style="color:#0284c7;">360</span>
          </div>
          <input id="sens-dpi-slider" type="range" min="320" max="750" value="360" oninput="document.getElementById('sens-dpi-val').textContent=this.value">
        </div>

        <p class="note-text">
          ⚠️ هذه قيم مقترحة وليست إعدادات رسمية أو مضمونة. تغيير DPI يكون يدوياً من خيارات المطور.
        </p>
      </div>
    </div>

    <!-- DPI View -->
    <div id="view-dpi" class="view">
      <h3 class="section-title">📱 حاسبة DPI</h3>
      <div class="white-card">
        <div class="form-group">
          <label>DPI الحالي إذا كنت تعرفه</label>
          <input id="current-dpi" class="form-control" type="number" placeholder="DPI الحالي تقريبا: 320" />
        </div>

        <div class="form-group">
          <label>فئة الهاتف</label>
          <select id="dpi-tier" class="form-control">
            <option value="low">ضعيف</option>
            <option value="mid">متوسط</option>
            <option value="high">قوي</option>
          </select>
        </div>

        <button class="btn-gradient" onclick="calculateDPI()">حساب DPI المقترح</button>

        <div class="dpi-result-box">
          <div style="font-size:0.85rem; color:#64748b; font-weight:700;">القيمة المقترحة</div>
          <div class="dpi-num" id="dpi-rec-num">—</div>
          <div class="dpi-range" id="dpi-rec-range">اختر فئة هاتفك واضغط حساب</div>
        </div>

        <p class="note-text">
          لتغييره: <strong>الإعدادات ← خيارات المطور ← Smallest width (أصغر عرض)</strong>.<br/>
          سجّل القيمة الأصلية قبل التغيير حتى تستطيع الرجوع إليها دائماً.
        </p>
      </div>
    </div>

    <!-- Tips View -->
    <div id="view-tips" class="view">
      <h3 class="section-title">🔥 أسرار الهيدشوت</h3>
      <div class="white-card">
        <div class="tip-item">
          <h4>1. طريقة السحب (Drag) الصحيحة</h4>
          <p>لا تسحب زر الإطلاق بكل قوتك إلى أعلى الشاشة؛ اجعل السحب قصيراً وسريعاً مع اتجاه حركة العدو.</p>
        </div>
        <div class="tip-item">
          <h4>2. حجم زر إطلاق النار</h4>
          <p>للـ One-Tap غالباً يكون الحجم بين 42% و55% مثالياً، وضعْه في مكان مريح لإبهامك لتفادي الضغط الخاطئ.</p>
        </div>
        <div class="tip-item">
          <h4>3. تجنّب الأرقام المبالغ فيها في DPI</h4>
          <p>رفع DPI أكثر من طاقة الهاتف يسبب ثقل اللمس أو توقف الواجهة. اكتفِ بزيادة بسيطة (40 إلى 100 نقطة) فوق الأصلي.</p>
        </div>
        <div class="tip-item">
          <h4>4. ثبات اللمس والشاشة</h4>
          <p>نظّف الشاشة قبل اللعب وتأكّد أن لاصقة الحماية (البيكلاص) غير متضررة لأنها تؤثر على سرعة الاستجابة.</p>
        </div>
      </div>
    </div>

    <!-- Profile View -->
    <div id="view-profile" class="view">
      <h3 class="section-title">👑 حسابي</h3>
      <div class="white-card">
        <div class="form-group">
          <label>اسمك فاللعبة</label>
          <input id="profile-name" class="form-control" type="text" placeholder="اكتب اسمك في اللعبة" />
        </div>
        <button class="btn-gradient" onclick="saveName()">حفظ الاسم</button>
      </div>

      <div class="white-card">
        <h3 style="font-size:1.05rem; font-weight:800; margin-bottom:12px;">تابعنا 💙</h3>
        <a href="https://tiktok.com/@novadz22" target="_blank" rel="noopener noreferrer" class="social-btn social-tiktok">
          🎵 تابعنا على تيك توك (@novadz22)
        </a>
        <a href="https://www.youtube.com/@NOVA_Xg" target="_blank" rel="noopener noreferrer" class="social-btn social-youtube">
          ▶️ اشترك في اليوتيوب (@NOVA_Xg)
        </a>
        <a href="https://t.me/novagamingdz" target="_blank" rel="noopener noreferrer" class="social-btn social-telegram">
          ✈️ اشترك في قناة التليجرام
        </a>
      </div>

      <div class="white-card">
        <h3 style="font-size:1rem; font-weight:800; margin-bottom:6px;">عن التطبيق</h3>
        <p style="font-size:0.84rem; color:#475569; line-height:1.6; font-weight:600;">
          <strong>NOVA Gaming</strong> يعطيك إعدادات مقترحة للحساسية وحجم زر النار وDPI حسب هاتفك. هو أداة مساعدة فقط وغير تابع لشركة Garena.
        </p>
      </div>
    </div>

  </div>

  <!-- Bottom Navigation -->
  <nav id="bottom-nav" class="bottom-nav hidden">
    <button class="nav-btn active" data-tab="home" onclick="switchTab('home')">
      <span class="ico">🏠</span><span>الرئيسية</span>
    </button>
    <button class="nav-btn" data-tab="sens" onclick="switchTab('sens')">
      <span class="ico">🎯</span><span>الحساسية</span>
    </button>
    <button class="nav-btn" data-tab="tips" onclick="switchTab('tips')">
      <span class="ico">🔥</span><span>النصائح</span>
    </button>
    <button class="nav-btn" data-tab="profile" onclick="switchTab('profile')">
      <span class="ico">😄</span><span>حسابي</span>
    </button>
  </nav>

  <script>
    const STORAGE_KEY = 'nova_gaming_player_name';

    function showToast(msg) {
      const t = document.getElementById('toast');
      t.textContent = msg;
      t.style.display = 'block';
      setTimeout(() => t.style.display = 'none', 2200);
    }

    function syncPlayerName(name) {
      const clean = (name || '').trim() || '༺Zwawi23༻';
      localStorage.setItem(STORAGE_KEY, clean);
      document.getElementById('splash-name').value = clean;
      document.getElementById('profile-name').value = clean;
      document.getElementById('home-player-name').textContent = clean;
    }

    function enterApp() {
      const name = document.getElementById('splash-name').value;
      syncPlayerName(name);
      document.getElementById('splash-screen').classList.add('hidden');
      document.getElementById('main-app').classList.remove('hidden');
      document.getElementById('bottom-nav').classList.remove('hidden');
      detectDevice();
    }

    function saveName() {
      const name = document.getElementById('profile-name').value;
      syncPlayerName(name);
      showToast('تم حفظ الاسم بنجاح ✅');
    }

    function switchTab(tab) {
      document.querySelectorAll('.view').forEach(v => v.classList.remove('active'));
      const target = document.getElementById('view-' + tab);
      if (target) target.classList.add('active');

      document.querySelectorAll('.nav-btn').forEach(b => {
        b.classList.toggle('active', b.dataset.tab === tab);
      });
      window.scrollTo({ top: 0, behavior: 'smooth' });
    }

    function detectDevice() {
      const cores = navigator.hardwareConcurrency || 4;
      const ram = navigator.deviceMemory || 2;
      const ua = navigator.userAgent || '';

      let tier = 'low';
      let tierText = 'ضعيف';
      if (ram >= 6 && cores >= 8) { tier = 'high'; tierText = 'قوي'; }
      else if (ram >= 4 || cores >= 6) { tier = 'mid'; tierText = 'متوسط'; }

      let modelGuess = 'جهاز أندرويد';
      const match = ua.match(/Android[^;]+;\s*([^)]+)\)/i);
      if (match && match[1]) {
        modelGuess = match[1].replace(/Build\/.*$/i, '').trim();
      }

      document.getElementById('detected-model').textContent = modelGuess + ' 📱';
      document.getElementById('detected-meta').textContent = `الأداء المكتشف: ${tierText} • ${cores} أنوية • RAM ≈ ${ram}GB`;
      document.getElementById('phone-model').value = modelGuess !== 'جهاز أندرويد' ? modelGuess : '';
      document.getElementById('phone-tier').value = tier;
      document.getElementById('dpi-tier').value = tier;

      const brands = ['Samsung', 'Xiaomi', 'Redmi', 'Poco', 'Realme', 'Oppo', 'Vivo', 'Infinix', 'Tecno', 'Huawei', 'Honor'];
      const foundBrand = brands.find(b => modelGuess.toLowerCase().includes(b.toLowerCase()) || ua.toLowerCase().includes(b.toLowerCase()));
      if (foundBrand) document.getElementById('phone-brand').value = foundBrand;
    }

    function generateSens() {
      const tier = document.getElementById('phone-tier').value;
      const style = document.getElementById('play-style').value;

      let base = { general: 175, red: 165, s2x: 155, s4x: 145, sniper: 110, free: 130, fire: 50, dpi: 440 };

      if (tier === 'low') {
        base = { general: 192, red: 182, s2x: 172, s4x: 160, sniper: 118, free: 142, fire: 46, dpi: 380 };
      } else if (tier === 'high') {
        base = { general: 160, red: 150, s2x: 142, s4x: 134, sniper: 105, free: 120, fire: 54, dpi: 540 };
      }

      if (style === 'headshot') {
        base.general = Math.min(200, base.general + 6);
        base.red = Math.min(200, base.red + 8);
        base.fire = Math.max(40, base.fire - 3);
      } else if (style === 'rush') {
        base.general = Math.min(200, base.general + 8);
        base.fire = Math.min(62, base.fire + 4);
      } else if (style === 'sniper') {
        base.sniper = Math.min(200, base.sniper + 22);
        base.s4x = Math.min(200, base.s4x + 6);
      }

      document.getElementById('val-general').textContent = base.general;
      document.getElementById('val-red').textContent = base.red;
      document.getElementById('val-2x').textContent = base.s2x;
      document.getElementById('val-4x').textContent = base.s4x;
      document.getElementById('val-sniper').textContent = base.sniper;
      document.getElementById('val-free').textContent = base.free;

      document.getElementById('fire-btn-slider').value = base.fire;
      document.getElementById('fire-btn-val').textContent = base.fire + '%';
      document.getElementById('sens-dpi-slider').value = base.dpi;
      document.getElementById('sens-dpi-val').textContent = base.dpi;
      document.getElementById('gen-status').textContent = 'تم التوليد ✅';
      showToast('تم توليد الإعدادات المقترحة 🎯');
    }

    function calculateDPI() {
      const current = parseInt(document.getElementById('current-dpi').value, 10);
      const tier = document.getElementById('dpi-tier').value;

      let rec = 360, min = 340, max = 380;
      if (tier === 'low') {
        rec = !isNaN(current) ? Math.min(480, Math.max(360, current + 40)) : 380;
        min = Math.max(340, rec - 20);
        max = Math.min(500, rec + 20);
      } else if (tier === 'mid') {
        rec = !isNaN(current) ? Math.min(580, Math.max(440, current + 80)) : 500;
        min = rec - 30;
        max = Math.min(600, rec + 30);
      } else {
        rec = !isNaN(current) ? Math.min(720, Math.max(520, current + 120)) : 600;
        min = rec - 40;
        max = Math.min(750, rec + 40);
      }

      document.getElementById('dpi-rec-num').textContent = rec;
      document.getElementById('dpi-rec-range').textContent = `النطاق الآمن: DPI (${min} - ${max})`;
      showToast('تم حساب DPI المقترح 📱');
    }

    // Load saved name on startup
    syncPlayerName(localStorage.getItem(STORAGE_KEY) || '༺Zwawi23༻');
  </script>
</body>
</html>
