package X;

import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2073307xY implements InterfaceC1181410gjw {
    public final TextView LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final int LJFF;
    public final int LJI;

    @Override // X.InterfaceC1181410gjw
    public final void reset() {
        C2072007xL.LIZ(this.LIZ);
    }

    @Override // X.InterfaceC1181410gjw
    public final void LIZ(float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (f > 0.0f) {
            double d = f;
            if (0.0d <= d && d <= 1.0d) {
                TextView textView = this.LIZ;
                float f2 = this.LJ;
                float f3 = this.LIZIZ;
                textView.setTextSize(0, ((f2 - f3) * f) + f3);
                if (this.LIZJ > 0) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        int i = this.LJFF;
                        marginLayoutParams2.leftMargin = (int) (((i - r0) * f) + this.LIZJ);
                    }
                }
                if (this.LIZLLL > 0) {
                    ViewGroup.LayoutParams layoutParams2 = this.LIZ.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        int i2 = this.LJI;
                        marginLayoutParams.rightMargin = (int) (((i2 - r0) * f) + this.LIZLLL);
                    }
                }
            }
        }
    }

    public C2073307xY(TextView view, float f, int i, int i2) {
        int i3;
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        if ((i2 & 4) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        i = (i2 & 8) != 0 ? -1 : i;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = f;
        this.LIZJ = i3;
        this.LIZLLL = i;
        this.LJ = view.getTextSize();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i4 = marginLayoutParams6.leftMargin;
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                i4 = marginLayoutParams.leftMargin;
            } else {
                i4 = 0;
            }
        }
        this.LJFF = i4;
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            i5 = marginLayoutParams5.rightMargin;
        } else {
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                i5 = marginLayoutParams2.rightMargin;
            } else {
                i5 = 0;
            }
        }
        this.LJI = i5;
        if (i > 0) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                final int i6 = marginLayoutParams3.rightMargin;
                ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
                if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                    marginLayoutParams4.rightMargin = i;
                }
                C2072007xL.LIZIZ(view, new Runnable() { // from class: X.07xX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams7;
                        ViewGroup.LayoutParams layoutParams7 = this.a.LIZ.getLayoutParams();
                        if ((layoutParams7 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                            marginLayoutParams7.rightMargin = i6;
                        }
                    }
                });
            }
        }
        view.setTextSize(0, f);
        C2072007xL.LIZIZ(view, new Runnable() { // from class: X.07xZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2073307xY c2073307xY = this.a;
                c2073307xY.LIZ.setTextSize(0, c2073307xY.LJ);
            }
        });
    }
}
