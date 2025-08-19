package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Awo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283310Awo extends C283300Awn implements InterfaceC283320Awp {
    public final HashSet<View> e;
    public View f;

    @Override // X.InterfaceC283320Awp
    public final void reset() {
    }

    public final HashSet<View> getAutoGoneViewSet() {
        return this.e;
    }

    public final View getLastSeparateView() {
        return this.f;
    }

    public final void setLastSeparateView(View view) {
        this.f = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C283310Awo(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new HashSet<>();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.dsl1.sl.v.PdpFlexWidthElementView", "com_bytedance_android_livesdk_dslservice_slice_view_PdpFlexWidthElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
