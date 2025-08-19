package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.button.ripple.SplashRippleButton;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21358118bQ extends C21366018ch {
    public SplashRippleButton d;
    public C21364518cS e;
    public ImageView f;
    public InterfaceC21355618b1 g;
    public C21369918dK h;
    public C21355518b0 i;

    @Override // X.C21366018ch, X.InterfaceC21346718Za
    public View getCustomView() {
        InterfaceC21355618b1 interfaceC21355618b1 = this.g;
        if (interfaceC21355618b1 != null && interfaceC21355618b1.isRunning()) {
            interfaceC21355618b1.stop();
        }
        return this.d;
    }

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        SplashRippleButton splashRippleButton;
        boolean z = false;
        if (motionEvent != null) {
            C21369918dK c21369918dK = this.h;
            C21355518b0 c21355518b0 = this.i;
            if (c21355518b0 != null && c21355518b0.LIZ && c21369918dK != null) {
                c21369918dK.LIZIZ(motionEvent);
            } else if (motionEvent.getAction() == 1 && (splashRippleButton = this.d) != null) {
                if (splashRippleButton.LIZJ(motionEvent.getX(), motionEvent.getY())) {
                    LJIIJ(motionEvent.getX(), motionEvent.getY());
                } else {
                    AbstractC21360818br mEventCallBack = getMEventCallBack();
                    if (mEventCallBack != null) {
                        mEventCallBack.LJFF(new PointF(motionEvent.getX(), motionEvent.getY()), null, null);
                    }
                }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.but.ripple.RippleButtonContainerView", "com_ss_android_ad_splash_button_ripple_RippleButtonContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21358118bQ(Context context, C21359518be styleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleProviderWrapper, "styleProviderWrapper");
        new LinkedHashMap();
        super(context, styleProviderWrapper);
    }

    public final void LJIIJ(float f, float f2) {
        HashMap<String, Object> map = new HashMap<>();
        C21364518cS c21364518cS = this.e;
        if (c21364518cS != null && c21364518cS.LIZ == 1) {
            map.put("is_countdown", 1);
        }
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            PointF pointF = new PointF(f, f2);
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("refer", "semicircle");
            mEventCallBack.LJI(null, pointF, map2, map, 0);
        }
    }
}
