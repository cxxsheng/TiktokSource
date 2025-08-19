package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.vlayout.ExposeLinearLayoutManagerEx;

/* renamed from: X.0OBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC619430OBe {
    public final ExposeLinearLayoutManagerEx LIZ;
    public int LIZIZ = Integer.MIN_VALUE;

    public abstract int LIZIZ(View view);

    public abstract int LIZJ(View view);

    public abstract int LIZLLL(View view);

    public abstract int LJ(View view);

    public abstract int LJFF();

    public abstract int LJI();

    public abstract int LJII();

    public abstract int LJIIIIZZ();

    public abstract int LJIIIZ();

    public abstract void LJIIJ(int i);

    public AbstractC619430OBe(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
        this.LIZ = exposeLinearLayoutManagerEx;
    }

    public static AbstractC619430OBe LIZ(final ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx, int i) {
        if (i != 0) {
            if (i == 1) {
                return new AbstractC619430OBe(exposeLinearLayoutManagerEx) { // from class: X.0OBn
                    @Override // X.AbstractC619430OBe
                    public final int LJFF() {
                        return this.LIZ.getHeight();
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LJII() {
                        return this.LIZ.getPaddingBottom();
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LJIIIIZZ() {
                        return this.LIZ.getPaddingTop();
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LJI() {
                        return this.LIZ.getHeight() - this.LIZ.getPaddingBottom();
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LJIIIZ() {
                        return (this.LIZ.getHeight() - this.LIZ.getPaddingTop()) - this.LIZ.getPaddingBottom();
                    }

                    @Override // X.AbstractC619430OBe
                    public final void LJIIJ(int i2) {
                        this.LIZ.offsetChildrenVertical(i2);
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LIZIZ(View view) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (!this.LIZ.isEnableMarginOverLap()) {
                            return this.LIZ.getDecoratedBottom(view) + marginLayoutParams.bottomMargin;
                        }
                        return this.LIZ.getDecoratedBottom(view);
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LIZLLL(View view) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        return this.LIZ.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LJ(View view) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (!this.LIZ.isEnableMarginOverLap()) {
                            return this.LIZ.getDecoratedTop(view) - marginLayoutParams.topMargin;
                        }
                        return this.LIZ.getDecoratedTop(view);
                    }

                    @Override // X.AbstractC619430OBe
                    public final int LIZJ(View view) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (!this.LIZ.isEnableMarginOverLap()) {
                            return this.LIZ.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                        }
                        return this.LIZ.getDecoratedMeasuredHeight(view);
                    }
                };
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return new AbstractC619430OBe(exposeLinearLayoutManagerEx) { // from class: X.0OBm
            @Override // X.AbstractC619430OBe
            public final int LJFF() {
                return this.LIZ.getWidth();
            }

            @Override // X.AbstractC619430OBe
            public final int LJII() {
                return this.LIZ.getPaddingRight();
            }

            @Override // X.AbstractC619430OBe
            public final int LJIIIIZZ() {
                return this.LIZ.getPaddingLeft();
            }

            @Override // X.AbstractC619430OBe
            public final int LJI() {
                return this.LIZ.getWidth() - this.LIZ.getPaddingRight();
            }

            @Override // X.AbstractC619430OBe
            public final int LJIIIZ() {
                return (this.LIZ.getWidth() - this.LIZ.getPaddingLeft()) - this.LIZ.getPaddingRight();
            }

            @Override // X.AbstractC619430OBe
            public final void LJIIJ(int i2) {
                this.LIZ.offsetChildrenHorizontal(i2);
            }

            @Override // X.AbstractC619430OBe
            public final int LIZIZ(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.LIZ.isEnableMarginOverLap()) {
                    return this.LIZ.getDecoratedRight(view) + marginLayoutParams.rightMargin;
                }
                return this.LIZ.getDecoratedRight(view);
            }

            @Override // X.AbstractC619430OBe
            public final int LIZLLL(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                return this.LIZ.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }

            @Override // X.AbstractC619430OBe
            public final int LJ(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.LIZ.isEnableMarginOverLap()) {
                    return this.LIZ.getDecoratedLeft(view) - marginLayoutParams.leftMargin;
                }
                return this.LIZ.getDecoratedLeft(view);
            }

            @Override // X.AbstractC619430OBe
            public final int LIZJ(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.LIZ.isEnableMarginOverLap()) {
                    return this.LIZ.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
                return this.LIZ.getDecoratedMeasuredWidth(view);
            }
        };
    }
}
