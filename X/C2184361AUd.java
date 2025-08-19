package X;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.os.TraceCompat;
import androidx.recyclerview.widget.AvatarLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.1AUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2184361AUd extends RecyclerView {
    public AvatarLayoutManager a;
    public C1AUW b;

    @Override // androidx.recyclerview.widget.RecyclerView
    public final String exceptionLabel() {
        return super.exceptionLabel();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter instanceof C1AUW) {
            super.setAdapter(adapter);
            this.b = (C1AUW) adapter;
            return;
        }
        throw new IllegalArgumentException("AvatarRecyclerView only support AvatarAdapter");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof AvatarLayoutManager) {
            super.setLayoutManager(layoutManager);
            this.a = (AvatarLayoutManager) layoutManager;
            return;
        }
        throw new IllegalArgumentException("AvatarRecyclerView only support AvatarLayoutManager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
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

    public C2184361AUd(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getScaleY() <= 0.0f || view.getScaleX() <= 0.0f) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void scrollStep(int i, int i2, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        TraceCompat.beginSection("RV Scroll");
        fillRemainingScrollValues(this.mState);
        Pair pairLJIILLIIL = this.a.LJIILLIIL(this.mRecycler, this.mState, i, i2);
        int iIntValue = ((Integer) pairLJIILLIIL.first).intValue();
        int iIntValue2 = ((Integer) pairLJIILLIIL.second).intValue();
        TraceCompat.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iIntValue;
            iArr[1] = iIntValue2;
        }
    }
}
