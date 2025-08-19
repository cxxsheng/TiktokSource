package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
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

/* renamed from: X.18ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21365718ce extends C21366018ch implements InterfaceC21372218dh {
    public boolean d;
    public boolean e;
    public View f;
    public InterfaceC21363318cG g;
    public C21342618Xl h;
    public C21410618jt i;
    public long j;

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
    }

    @Override // X.C21366018ch, X.C18ZR
    public final boolean LIZIZ() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C2354571GzU c2354571GzU;
        super.onDetachedFromWindow();
        C21410618jt c21410618jt = this.i;
        if (c21410618jt != null && (c2354571GzU = c21410618jt.LIZJ) != null) {
            c2354571GzU.release();
        }
    }

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        InterfaceC21363318cG interfaceC21363318cG;
        if (motionEvent != null && (interfaceC21363318cG = this.g) != null) {
            zOnTouchEvent = interfaceC21363318cG.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.medal.SplashMedalSlideContainerView", "com_ss_android_ad_splash_slide_medal_SplashMedalSlideContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        C21342618Xl c21342618Xl;
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        HashMap<String, Object> map = new HashMap<>();
        map.put("trigger_method", "slide_up");
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("refer", "splash");
        if (slideOverInfo.LIZ) {
            if (this.d && (c21342618Xl = this.h) != null) {
                if (!this.e) {
                    this.e = true;
                    C21371218dX c21371218dX = new C21371218dX();
                    c21371218dX.LIZJ = c21342618Xl;
                    c21371218dX.LIZLLL = this.j;
                    LJIIIZ(27, c21371218dX, new InterfaceC21372818dn() { // from class: X.18dT
                        @Override // X.InterfaceC21372818dn
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC21372818dn
                        public final void LIZIZ() {
                            View view = this.LIZ.f;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            C21410618jt c21410618jt = this.LIZ.i;
                            if (c21410618jt != null) {
                                C2354571GzU c2354571GzU = c21410618jt.LIZJ;
                                if (c2354571GzU != null) {
                                    c2354571GzU.LIZJ(c21410618jt.LIZ);
                                }
                                C2354571GzU c2354571GzU2 = c21410618jt.LIZJ;
                                if (c2354571GzU2 != null) {
                                    c2354571GzU2.release();
                                }
                            }
                            this.LIZ.i = null;
                        }
                    });
                }
            } else {
                SlideStrategyType slideStrategyType = slideOverInfo.LJFF;
                if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_NORMAL) {
                    map.put("line_segment_distance", Float.valueOf(slideOverInfo.LJI));
                } else if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_TRACK) {
                    map.put("slide_distance", Float.valueOf(slideOverInfo.LJI));
                }
                AbstractC21360818br mEventCallBack = getMEventCallBack();
                if (mEventCallBack != null) {
                    mEventCallBack.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map2, map, 0);
                }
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
        splashMonitorEventManagerLIZ.getClass();
        SplashMonitorEventManager.LJFF(i, i2, 27, z);
    }

    public C21365718ce(Context context, C21359518be styleProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleProvider, "styleProvider");
        new LinkedHashMap();
        super(context, styleProvider);
    }
}
