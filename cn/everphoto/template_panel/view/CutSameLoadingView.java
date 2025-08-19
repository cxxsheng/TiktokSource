package cn.everphoto.template_panel.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.dux.drawable.doubleballV2.DoubleV2Scene;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CutSameLoadingView extends DoubleColorBallAnimationView {
    @Override // com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZJ();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            LIZIZ();
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutSameLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, DoubleV2Scene.defaultscene.name());
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
