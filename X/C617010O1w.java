package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.uikit.roundedlayout.RoundedLayoutHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617010O1w extends ConstraintLayout {
    public final RoundedLayoutHelper a;

    public final void setRadius(float f) {
        this.a.setRadius((int) f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C617010O1w(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RoundedLayoutHelper(0, context, null, this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a.shouldSuperDispatchDrawDirectly()) {
            super.dispatchDraw(canvas);
        } else {
            this.a.dispatchDraw(canvas);
            super.dispatchDraw(canvas);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.dyn8.com.ECRoundedConstraintLayout", "com_bytedance_android_ec_window_base_dynamicview_common_ECRoundedConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.onSizeChanged(i, i2);
    }
}
