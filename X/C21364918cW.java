package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364918cW extends C21366418cl implements InterfaceC21372218dh {
    public InterfaceC21363318cG d;
    public int e;
    public int f;

    @Override // X.C21366418cl, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC21363318cG interfaceC21363318cG;
        if (motionEvent != null && (interfaceC21363318cG = this.d) != null) {
            interfaceC21363318cG.onTouchEvent(motionEvent);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.unit.v.NewSlideContainerView", "com_ss_android_ad_splash_unit_view_NewSlideContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        HashMap<String, Object> map = new HashMap<>();
        map.put("trigger_method", "slide_up");
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("refer", "slide");
        if (slideOverInfo.LIZ) {
            SlideStrategyType slideStrategyType = slideOverInfo.LJFF;
            if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_NORMAL) {
                map.put("line_segment_distance", Float.valueOf(slideOverInfo.LJI));
            } else if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_TRACK) {
                map.put("slide_distance", Float.valueOf(slideOverInfo.LJI));
            }
            AbstractC21360818br mEventCallBack = getMEventCallBack();
            if (mEventCallBack != null) {
                mEventCallBack.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map2, map, this.e);
            }
        } else {
            AbstractC21360818br mEventCallBack2 = getMEventCallBack();
            if (mEventCallBack2 != null) {
                mEventCallBack2.LJFF(new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map2, map);
            }
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
        int i = (int) (slideOverInfo.LIZLLL - slideOverInfo.LIZIZ);
        int i2 = (int) (slideOverInfo.LJ - slideOverInfo.LIZJ);
        boolean z = slideOverInfo.LIZ;
        int i3 = this.f;
        splashMonitorEventManagerLIZ.getClass();
        SplashMonitorEventManager.LJFF(i, i2, i3, z);
    }

    public C21364918cW(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.f = -1;
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("trigger_method", "slide_up");
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("refer", "slide");
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(f, f2), map2, map, 0);
        }
    }
}
