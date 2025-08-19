package X;

import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.1Gon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347941Gon extends ViewGroup {
    public ConstraintSet a;

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2347961Gop();
    }

    public ConstraintSet getConstraintSet() {
        if (this.a == null) {
            this.a = new ConstraintSet();
        }
        ConstraintSet constraintSet = this.a;
        constraintSet.getClass();
        int childCount = getChildCount();
        constraintSet.LIZ.clear();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C2347961Gop c2347961Gop = (C2347961Gop) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!constraintSet.LIZ.containsKey(Integer.valueOf(id))) {
                    constraintSet.LIZ.put(Integer.valueOf(id), new ConstraintSet.Constraint(i));
                }
                ConstraintSet.Constraint constraint = constraintSet.LIZ.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                    constraint.LIZJ(id, c2347961Gop);
                    if (constraintHelper instanceof Barrier) {
                        constraint.LJJLL = 1;
                        Barrier barrier = (Barrier) constraintHelper;
                        constraint.LJJLJLI = barrier.getType();
                        constraint.LJJZ = barrier.getReferencedIds();
                    }
                }
                constraint.LIZJ(id, c2347961Gop);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
        return this.a;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2347961Gop(getContext(), attributeSet);
    }

    @Override // android.view.View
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
}
