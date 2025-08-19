package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1066803zb extends AbstractC1064903zI {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1066803zb(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = C357840Dtj.LIZIZ(12);
        Double dValueOf = Double.valueOf(4.5d);
        this.c = C357840Dtj.LIZIZ(dValueOf);
        this.d = C357840Dtj.LIZIZ(dValueOf);
        this.e = C357840Dtj.LIZIZ(12);
        this.f = C357840Dtj.LIZIZ(9);
    }

    @Override // X.AbstractC1064903zI, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sta12.ECWindowSearchProductLoadingView", "com_bytedance_android_ec_window_base_status_ECWindowSearchProductLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
