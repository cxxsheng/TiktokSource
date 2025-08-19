package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: X.0X5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847280X5n extends Animation {
    public final View a;
    public final int b;
    public final int c;
    public int d;
    public int e;

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return true;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View view = this.a;
        if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
            layoutParams2.height = this.d + ((int) ((this.b - r1) * f));
        }
        View view2 = this.a;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.width = this.e + ((int) ((this.c - r1) * f));
        }
        View view3 = this.a;
        if (view3 != null) {
            view3.requestLayout();
        }
    }

    public C847280X5n(View view, int i, int i2) {
        this.a = view;
        this.b = i;
        this.c = i2;
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i, int i2, int i3, int i4) {
        this.d = i2;
        this.e = i;
        super.initialize(i, i2, i3, i4);
    }
}
