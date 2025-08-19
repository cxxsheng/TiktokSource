package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21358518bU extends C21366018ch implements InterfaceC21372218dh {
    public InterfaceC21363318cG d;

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        if (slideOverInfo.LIZ) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("refer", "slide");
            AbstractC21360818br mEventCallBack = getMEventCallBack();
            if (mEventCallBack != null) {
                mEventCallBack.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map, null, 3);
                return;
            }
            return;
        }
        AbstractC21360818br mEventCallBack2 = getMEventCallBack();
        if (mEventCallBack2 == null) {
            return;
        }
        mEventCallBack2.LJFF(new PointF(slideOverInfo.LIZLLL, slideOverInfo.LJ), null, null);
    }

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (motionEvent == null) {
            zOnTouchEvent = true;
        } else {
            InterfaceC21363318cG interfaceC21363318cG = this.d;
            if (interfaceC21363318cG != null) {
                zOnTouchEvent = interfaceC21363318cG.onTouchEvent(motionEvent);
            } else {
                zOnTouchEvent = false;
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.enh1.SplashEnhanceSlideContainerView", "com_ss_android_ad_splash_slide_enhance_SplashEnhanceSlideContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21358518bU(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
    }
}
