package X;

import Y.ACListenerS81S0100000_44;
import Y.ARunnableS175S0200000_44;
import Y.ARunnableS380S0100000_44;
import Y.ATListenerS458S0200000_44;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.core.shake.BDASplashShakeStrategy;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.18Zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21348518Zs extends RelativeLayout implements SensorEventListener, C18ZR {
    public final C18YE a;
    public final String b;
    public final Vibrator c;
    public MediaPlayer d;
    public boolean e;
    public RelativeLayout f;
    public TextView g;
    public TextView h;
    public LinearLayout i;
    public TextView j;
    public ImageView k;
    public C2222208gT l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f4466m;
    public InterfaceC21348918Zw n;
    public C21355318ay o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    @Override // X.C18ZR
    public final boolean LIZIZ() {
        throw null;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public final boolean getHasShown$SplashAd_release() {
        return this.e;
    }

    private final int getMScreenHeight() {
        return ((Number) this.q.getValue()).intValue();
    }

    private final int getMScreenWidth() {
        return ((Number) this.p.getValue()).intValue();
    }

    private final BDASplashShakeStrategy getMShakeStrategy() {
        return (BDASplashShakeStrategy) this.r.getValue();
    }

    @Override // X.C18ZR
    public final void LJ() {
        SensorManager sensorManager = getMShakeStrategy().LIZIZ;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = null;
        AnimatorSet animatorSet = this.f4466m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f4466m = null;
    }

    @Override // X.C18ZR
    public final void LJII() {
        BDASplashShakeStrategy mShakeStrategy = getMShakeStrategy();
        mShakeStrategy.getClass();
        long j = C18WZ.LIZLLL().LJIILIIL;
        if (j == 0) {
            j = mShakeStrategy.LIZ.LJIIIIZZ;
        }
        TimonTransmit.android_view_View_postDelayed(this, new ARunnableS175S0200000_44(mShakeStrategy, this, 6), j);
    }

    @Override // X.C18ZR
    public final void LIZJ() {
        if (!this.e) {
            BDASplashShakeStrategy mShakeStrategy = getMShakeStrategy();
            mShakeStrategy.LJIIIZ = false;
            mShakeStrategy.LJ = 0;
            mShakeStrategy.LIZLLL = 0.0f;
            mShakeStrategy.LJFF = 0L;
            mShakeStrategy.LJI = 0L;
            mShakeStrategy.LIZ()[0] = 0.0f;
            mShakeStrategy.LIZ()[1] = 0.0f;
            mShakeStrategy.LIZ()[2] = 0.0f;
            float[] fArr = mShakeStrategy.LJIIIIZZ;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            C21355318ay c21355318ay = this.o;
            if (c21355318ay != null) {
                c21355318ay.start();
            }
            C2198208cb.LJFF(this.f, 0);
            C2198208cb.LJFF(this.g, 0);
            C2198208cb.LJFF(this.i, 0);
        }
        getMShakeStrategy().LIZJ(this);
    }

    public final void setHasShown$SplashAd_release(boolean z) {
        this.e = z;
    }

    public final void setShakeAdCallBack(InterfaceC21348918Zw shakeAdCallBack) {
        Intrinsics.checkNotNullParameter(shakeAdCallBack, "shakeAdCallBack");
        this.n = shakeAdCallBack;
    }

    private final void setGuideClickEvent(RelativeLayout relativeLayout) {
        int i = this.a.LJFF;
        if (i != 1 && i != 2) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS458S0200000_44(this, relativeLayout, 0));
    }

    @Override // X.C18ZR
    public final void LJFF(int i) {
        SensorManager sensorManager = getMShakeStrategy().LIZIZ;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.d = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.sha16.BDASplashShakeView", "com_ss_android_ad_splash_core_shake_BDASplashShakeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSensorChanged(android.hardware.SensorEvent r15) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21348518Zs.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public final void LIZ(C21348218Zp c21348218Zp, C21348618Zt c21348618Zt) {
        String strLJIILJJIL;
        String str = null;
        if (C21342318Xi.LJ(this.b)) {
            strLJIILJJIL = this.b;
        } else {
            C21342218Xh c21342218Xh = this.a.LIZJ;
            if (c21342218Xh != null && c21342218Xh.LIZJ() && C21342318Xi.LJIL(c21342218Xh.LIZLLL, C18WR.LJII())) {
                strLJIILJJIL = C21342318Xi.LJIILJJIL(c21342218Xh.LIZLLL);
                str = c21342218Xh.LJ;
            } else {
                return;
            }
        }
        if (strLJIILJJIL != null) {
            AdImageParams adImageParams = new AdImageParams();
            adImageParams.LJI = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(strLJIILJJIL);
            adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
            adImageParams.LJFF = str;
            c21348218Zp.LIZIZ(c21348618Zt, adImageParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.18Zt] */
    public C21348518Zs(Context context, C18YE mShakeAdInfo, C21351818aP c21351818aP) {
        String str;
        boolean z;
        String tipsTextStr;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RelativeLayout relativeLayout;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mShakeAdInfo, "mShakeAdInfo");
        new LinkedHashMap();
        super(context);
        this.a = mShakeAdInfo;
        this.b = null;
        Object systemService = C18WZ.LJII.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.c = (Vibrator) systemService;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(context, 46));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(context, 45));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 47));
        str = "";
        if (mShakeAdInfo.LJFF == 3) {
            if (c21351818aP != null && (str2 = c21351818aP.LJIIIIZZ) != null) {
                str = str2;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, 0, (int) (getMScreenHeight() * 0.12f));
            layoutParams.addRule(12);
            layoutParams.addRule(14);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            C2222208gT c2222208gT = new C2222208gT(context2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2222208gT, layoutParams);
            String str3 = mShakeAdInfo.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str3, "shakeAdInfo.tipsText");
            c2222208gT.LIZ(str3, str);
            this.l = c2222208gT;
            C21348218Zp optimizedImageViewWrapper = c2222208gT.getOptimizedImageViewWrapper();
            c2222208gT.getOptimizedImageView();
            LIZ(optimizedImageViewWrapper, null);
            addView(c2222208gT);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2222208gT, new ACListenerS81S0100000_44(this, 0));
            return;
        }
        String str4 = mShakeAdInfo.LIZIZ;
        if (str4 == null || StringsKt__StringsKt.isBlank(str4) || this.e) {
            return;
        }
        SplashAdLogger.SHOW.aLogI("BDASplashShakeView", "展示摇一摇提示", 0L);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        C21348218Zp c21348218Zp = new C21348218Zp(context3);
        ImageView imageViewLIZ = c21348218Zp.LIZ(null);
        int iLIZIZ = (int) C2198208cb.LIZIZ(imageViewLIZ.getContext(), 80.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iLIZIZ, iLIZIZ);
        layoutParams2.addRule(14);
        layoutParams2.addRule(10);
        layoutParams2.topMargin = (int) C2198208cb.LIZIZ(imageViewLIZ.getContext(), 7.0f);
        float f6 = mShakeAdInfo.LJIJJLI;
        imageViewLIZ.setAlpha(f6 == 0.0f ? 1.0f : f6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams2);
        LIZ(c21348218Zp, new InterfaceC21372118dg() { // from class: X.18Zt
            @Override // X.InterfaceC21372118dg
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZLLL() {
            }

            @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
            public final void onSuccess(AdImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZ() {
                C2198208cb.LJFF(this.LIZ.f, 8);
                C2198208cb.LJFF(this.LIZ.g, 8);
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZJ(InterfaceC21355618b1 animatable) {
                Intrinsics.checkNotNullParameter(animatable, "animatable");
                this.LIZ.o = new C21355318ay(animatable);
            }

            @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
            public final void onFailed(String str5, Throwable th) {
                C2198208cb.LJFF(this.LIZ.f, 8);
                C2198208cb.LJFF(this.LIZ.g, 8);
            }
        });
        this.h = new TextView(getContext());
        if (!C18WZ.LIZLLL().LJIIIZ && mShakeAdInfo.LJFF != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            TextView textView = this.h;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shakeTipsTextView");
                textView = null;
            }
            textView.setGravity(17);
        }
        String str5 = (c21351818aP == null || (str5 = c21351818aP.LJIIIIZZ) == null) ? "" : str5;
        if (StringsKt__StringsKt.isBlank(str5) && z) {
            str5 = "摇一摇前往第三方页面";
        }
        if (C18WZ.LIZLLL().LJIIIZ) {
            tipsTextStr = str5;
        } else {
            tipsTextStr = mShakeAdInfo.LIZIZ;
        }
        TextView textView2 = this.h;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shakeTipsTextView");
            textView2 = null;
        }
        Intrinsics.checkNotNullExpressionValue(tipsTextStr, "tipsTextStr");
        StringBuilder sb = new StringBuilder();
        if (z) {
            int length = tipsTextStr.length();
            int i = mShakeAdInfo.LJII;
            if (1 <= i && i < length) {
                String strSubstring = tipsTextStr.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append("\n");
                String strSubstring2 = tipsTextStr.substring(mShakeAdInfo.LJII, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring2);
            } else {
                sb.append(tipsTextStr);
            }
        } else {
            sb.append(tipsTextStr);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sv.toString()");
        textView2.setText(string);
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shakeTipsTextView");
            textView3 = null;
        }
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061a95));
        if (z) {
            f = 12.0f;
        } else {
            f = 14.0f;
        }
        TextView textView4 = this.h;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shakeTipsTextView");
            textView4 = null;
        }
        textView4.setTextSize(1, f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(12);
        layoutParams3.addRule(14);
        Context context4 = getContext();
        if (z) {
            f2 = 16.0f;
        } else {
            f2 = 21.0f;
        }
        layoutParams3.bottomMargin = (int) C2198208cb.LIZIZ(context4, f2);
        TextView textView5 = this.h;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shakeTipsTextView");
            textView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, layoutParams3);
        PointF pointF = mShakeAdInfo.LJIJI;
        if (pointF != null) {
            f3 = pointF.x;
            f4 = pointF.y;
        } else {
            f3 = 0.5f;
            f4 = 0.82f;
        }
        Context context5 = getContext();
        if (z) {
            f5 = 132.0f;
        } else {
            f5 = 120.0f;
        }
        int iLIZIZ2 = (int) C2198208cb.LIZIZ(context5, f5);
        float mScreenWidth = getMScreenWidth() * f3;
        int i2 = iLIZIZ2 / 2;
        float f7 = i2;
        int i3 = (int) (mScreenWidth - f7);
        int mScreenHeight = (int) ((getMScreenHeight() * f4) - f7);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        relativeLayout2.setId(R.id.ys0);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout2, "com.ss.android.ad.splash.core.shake.BDASplashShakeView.showShakeTipsView()");
        relativeLayout2.setVisibility(4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        String str6 = mShakeAdInfo.LJIJJ;
        gradientDrawable.setColor(C21342318Xi.LJIILIIL(str6 != null ? str6 : "", "#BF161823"));
        relativeLayout2.setBackgroundDrawable(gradientDrawable);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iLIZIZ2, iLIZIZ2);
        layoutParams4.leftMargin = i3;
        layoutParams4.topMargin = C0X7D.LIZLLL(20, relativeLayout2) + mScreenHeight;
        layoutParams4.addRule(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, layoutParams4);
        setGuideClickEvent(relativeLayout2);
        this.f = relativeLayout2;
        relativeLayout2.addView(imageViewLIZ);
        RelativeLayout relativeLayout3 = this.f;
        if (relativeLayout3 != null) {
            TextView textView6 = this.h;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shakeTipsTextView");
                textView6 = null;
            }
            relativeLayout3.addView(textView6);
        }
        addView(this.f);
        if (C18WZ.LIZLLL().LJIIIZ) {
            if (C18WZ.LJJIJIIJI == null) {
                C18WZ.LJJIJIIJI = new C21346918Zc();
            }
            C18WZ.LJJIJIIJI.getClass();
            TextView textView7 = new TextView(getContext());
            textView7.setText(mShakeAdInfo.LIZLLL);
            textView7.setTextSize(1, 13.0f);
            textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            textView7.setGravity(17);
            textView7.setShadowLayer(3.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DA000000"));
            this.j = textView7;
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.__res_0x7f085c79);
            this.k = imageView;
            LinearLayout linearLayout = new LinearLayout(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new RelativeLayout.LayoutParams(-2, C0X7D.LIZLLL(18, linearLayout)));
            linearLayout.addView(this.j);
            linearLayout.addView(this.k);
            linearLayout.setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS81S0100000_44(this, 1));
            ViewGroup.LayoutParams layoutParams5 = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            layoutParams6.topMargin = mScreenHeight + iLIZIZ2 + C0X7D.LIZLLL(12, linearLayout);
            layoutParams6.leftMargin = (i3 + i2) - (linearLayout.getMeasuredWidth() / 2);
            this.i = linearLayout;
            addView(linearLayout);
        } else {
            if (str5.length() > 0) {
                TextView textView8 = new TextView(getContext());
                textView8.setText(str5);
                textView8.setTextSize(1, 12.0f);
                textView8.setTextColor(-1);
                textView8.setShadowLayer(1.5f, 0.0f, 0.8f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView8, new RelativeLayout.LayoutParams(-2, -2));
                textView8.setImportantForAccessibility(2);
                ViewGroup.LayoutParams layoutParams7 = textView8.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
                textView8.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                layoutParams8.topMargin = mScreenHeight + iLIZIZ2 + C0X7D.LIZLLL(12, textView8);
                layoutParams8.leftMargin = (i3 + i2) - (textView8.getMeasuredWidth() / 2);
                this.g = textView8;
                addView(textView8);
            }
            RelativeLayout relativeLayout4 = this.f;
            if (relativeLayout4 != null) {
                C0X7D.LIZ(relativeLayout4, str5);
            }
        }
        try {
            Context context6 = C18WZ.LJII;
            boolean zIsEnabled = ((AccessibilityManager) context6.getSystemService("accessibility")).isEnabled();
            boolean zLIZ = C0HHP.LIZ(context6);
            if (zIsEnabled && zLIZ && (relativeLayout = this.f) != null) {
                relativeLayout.setClickable(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.ut.acc22", "isaccena2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        RelativeLayout relativeLayout5 = this.f;
        if (relativeLayout5 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(relativeLayout5, new ARunnableS380S0100000_44(this, 15));
    }
}
