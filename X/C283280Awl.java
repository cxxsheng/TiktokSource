package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0Awl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283280Awl extends C283300Awn {
    public C283280Awl() {
        throw null;
    }

    public C283280Awl(Context context) {
        super(context, null, 0);
    }

    @Override // X.C283300Awn, com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.fal.SlcFallbackElementView", "com_bytedance_android_ecom_arch_slice_render_elements_fallback_SlcFallbackElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
