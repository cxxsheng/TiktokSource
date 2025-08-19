package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2071807xJ implements InterfaceC1181410gjw {
    public final View LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    @Override // X.InterfaceC1181410gjw
    public final void reset() {
        C2072007xL.LIZ(this.LIZ);
    }

    @Override // X.InterfaceC1181410gjw
    public final void LIZ(float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (f > 0.0f) {
            double d = f;
            if (0.0d <= d && d <= 1.0d) {
                ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
                int i = this.LJ;
                layoutParams.width = (int) (((i - r0) * f) + this.LIZIZ);
                ViewGroup.LayoutParams layoutParams2 = this.LIZ.getLayoutParams();
                int i2 = this.LJFF;
                layoutParams2.height = (int) (((i2 - r0) * f) + this.LIZJ);
                if (this.LIZLLL > 0) {
                    ViewGroup.LayoutParams layoutParams3 = this.LIZ.getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        int i3 = this.LJI;
                        marginLayoutParams.leftMargin = (int) (((i3 - r0) * f) + this.LIZLLL);
                    }
                }
                this.LIZ.requestLayout();
            }
        }
    }

    public C2071807xJ(int i, int i2, int i3, final View view) {
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = view.getWidth();
        this.LJFF = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i4 = marginLayoutParams4.leftMargin;
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                i4 = marginLayoutParams.leftMargin;
            } else {
                i4 = 0;
            }
        }
        this.LJI = i4;
        if (i3 > 0) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                final int i5 = marginLayoutParams2.leftMargin;
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams3.leftMargin = i3;
                }
                C2072007xL.LIZIZ(view, new Runnable() { // from class: X.07xK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams5;
                        ViewGroup.LayoutParams layoutParams5 = this.a.LIZ.getLayoutParams();
                        if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                            marginLayoutParams5.leftMargin = i5;
                        }
                    }
                });
            }
        }
        ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
        if (layoutParams5 != null) {
            final int i6 = layoutParams5.height;
            ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams6.height = i2;
            }
            C2072007xL.LIZIZ(view, new Runnable() { // from class: X.07iA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
                    if (layoutParams7 != null) {
                        layoutParams7.height = i6;
                    }
                    view.requestLayout();
                }
            });
        }
        ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
        if (layoutParams7 != null) {
            final int i7 = layoutParams7.width;
            ViewGroup.LayoutParams layoutParams8 = view.getLayoutParams();
            if (layoutParams8 != null) {
                layoutParams8.width = i;
            }
            C2072007xL.LIZIZ(view, new Runnable() { // from class: X.07qZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams9 = view.getLayoutParams();
                    if (layoutParams9 != null) {
                        layoutParams9.width = i7;
                    }
                    view.requestLayout();
                }
            });
        }
        view.requestLayout();
    }
}
