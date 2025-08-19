package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import defpackage.v2;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21357618bL extends C21366018ch implements C18DD {
    public final C21359518be d;
    public C21356818bD e;
    public C21356718bC f;
    public boolean g;
    public boolean h;

    public abstract boolean LJIIJ(C21356718bC c21356718bC);

    public final C21359518be getComplianceStyleProviderWrapper() {
        return this.d;
    }

    public final C21356718bC getMCommonRenderArea() {
        return this.f;
    }

    public final boolean getMIsDowngrade() {
        return this.h;
    }

    public final boolean getMIsFirstScreenSuccess() {
        return this.g;
    }

    @Override // X.C21366018ch, X.C18ZR
    public final void LJ() {
        BDASplashParallaxStrategy bDASplashParallaxStrategy;
        super.LJ();
        C21356818bD c21356818bD = this.e;
        if (c21356818bD != null && (bDASplashParallaxStrategy = c21356818bD.g) != null) {
            bDASplashParallaxStrategy.LJII(c21356818bD);
        }
    }

    private final HashMap<String, Object> getExtMap() {
        int i;
        HashMap<String, Object> map = new HashMap<>();
        C21356718bC c21356718bC = this.f;
        if (c21356718bC != null) {
            i = c21356718bC.LIZ;
        } else {
            i = 0;
        }
        map.put("compliance_type", Integer.valueOf(i));
        return map;
    }

    @Override // X.C18DD
    public final void LJI() {
        SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "AbsCommonRenderView", "扭转手势触发跳转，上报click埋点", 0L, 4, null);
        AbstractC21360818br abstractC21360818br = this.d.LIZLLL;
        if (abstractC21360818br != null) {
            abstractC21360818br.LJI(null, new PointF(0.0f, 0.0f), getExtMap(), getAdExtraMap(), 0);
        }
    }

    private final HashMap<String, Object> getAdExtraMap() {
        String str;
        boolean z;
        C21356918bE c21356918bE;
        C21356718bC c21356718bC = this.f;
        if (c21356718bC != null && (c21356918bE = c21356718bC.LJI) != null) {
            str = c21356918bE.LIZLLL;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return (HashMap) new Gson().fromJson(str, (Type) HashMap.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.com.AbsCommonRenderView", "getAdExtraMap", "java/lang/Exception", ProfileManager.VERSION);
                SplashAdLogger.aLogE$default(SplashAdLogger.SHOW, "AbsCommonRenderView", "adExtra解析异常", 0L, 4, null);
            }
        }
        return null;
    }

    public final void setMCommonRenderArea(C21356718bC c21356718bC) {
        this.f = c21356718bC;
    }

    public final void setMIsDowngrade(boolean z) {
        this.h = z;
    }

    public final void setMIsFirstScreenSuccess(boolean z) {
        this.g = z;
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上滑手势结束，success:");
        sb.append(slideOverInfo.LIZ);
        SplashAdLogger.aLogI$default(splashAdLogger, "AbsCommonRenderView", StringBuilderCache.release(sb), 0L, 4, null);
        if (slideOverInfo.LIZ) {
            SplashAdLogger.aLogI$default(splashAdLogger, "AbsCommonRenderView", "上滑手势触发跳转，上报click埋点", 0L, 4, null);
            AbstractC21360818br abstractC21360818br = this.d.LIZLLL;
            if (abstractC21360818br != null) {
                abstractC21360818br.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), getExtMap(), getAdExtraMap(), 0);
                return;
            }
            return;
        }
        SplashAdLogger.aLogI$default(splashAdLogger, "AbsCommonRenderView", "上滑手势未触发跳转，上报otherClick埋点", 0L, 4, null);
        AbstractC21360818br abstractC21360818br2 = this.d.LIZLLL;
        if (abstractC21360818br2 == null) {
            return;
        }
        abstractC21360818br2.LJFF(new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), getExtMap(), getAdExtraMap());
    }

    @Override // X.C21366018ch, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C21356718bC c21356718bC;
        boolean z = false;
        if (motionEvent != null && !this.h && (this.g || ((c21356718bC = this.f) != null && c21356718bC.LJ == 1))) {
            C21356818bD c21356818bD = this.e;
            if (c21356818bD != null) {
                c21356818bD.onTouchEvent(motionEvent);
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.com.AbsCommonRenderView", "com_ss_android_ad_splash_common_AbsCommonRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "AbsCommonRenderView", "触发slide click", 0L, 4, null);
    }

    public AbstractC21357618bL(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.d = complianceStyleProviderWrapper;
    }

    @Override // X.C18DD
    public final void LJIIIIZZ(float f, float f2) {
        SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "AbsCommonRenderView", "普通Button未触发跳转，上报otherClick埋点", 0L, 4, null);
        AbstractC21360818br abstractC21360818br = this.d.LIZLLL;
        if (abstractC21360818br != null) {
            abstractC21360818br.LJFF(new PointF(f, f2), getExtMap(), getAdExtraMap());
        }
    }

    public static void LJIIJJI(C21356718bC c21356718bC, boolean z, long j, String str) {
        if (c21356718bC == null) {
            return;
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
        int i = c21356718bC.LIZIZ;
        int i2 = c21356718bC.LIZ;
        splashMonitorEventManagerLIZ.getClass();
        SplashMonitorEventManager.LJII(i, j, i2, str, z);
    }
}
