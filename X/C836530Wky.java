package X;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C836530Wky extends CoordinatorLayout {
    public boolean a;
    public boolean b;

    public final boolean getEnableDrawChildOpt() {
        return this.a;
    }

    public final boolean getForceOptFrameLayout() {
        return this.b;
    }

    public final void setEnableDrawChildOpt(boolean z) {
        this.a = z;
    }

    public final void setForceOptFrameLayout(boolean z) {
        this.b = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.lay.op.DrawChildOptCoordinatorLayout", "com_ss_ugc_android_cachalot_common_layout_opt_DrawChildOptCoordinatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C836530Wky(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C836530Wky(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        boolean z = this.a;
        boolean z2 = this.b;
        if (z && (child instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) child;
            if (viewGroup.getChildCount() == 0 && viewGroup.getBackground() == null && viewGroup.getForeground() == null && !viewGroup.isFocused() && (!z2 || child.getClass() == FrameLayout.class)) {
                return false;
            }
        }
        if (!super.drawChild(canvas, child, j)) {
            return false;
        }
        return true;
    }
}
