package X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BRS extends C0BRT {
    public final int b;
    public final int c;

    public C0BRS(int i, Drawable drawable) {
        super(drawable);
        this.b = 1;
        this.c = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Drawable drawable = this.a;
        if (drawable != null) {
            int childCount = parent.getChildCount();
            int i = this.c;
            int i2 = 0;
            if (i != 51) {
                if (i != 58) {
                    if (i != 56) {
                        if (i == 57) {
                            while (i2 < childCount) {
                                if (i2 % 2 == 0) {
                                    View childAt = parent.getChildAt(i2);
                                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    int top = childAt.getTop() - marginLayoutParams.topMargin;
                                    int bottom = childAt.getBottom() + marginLayoutParams.bottomMargin;
                                    int right = childAt.getRight() + marginLayoutParams.rightMargin;
                                    int i3 = this.b;
                                    int i4 = right - i3;
                                    drawable.setBounds(i4, top, i3 + i4, bottom);
                                    drawable.draw(c);
                                }
                                if ((i2 - 1) % 4 == 0) {
                                    View childAt2 = parent.getChildAt(i2);
                                    ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                    int top2 = childAt2.getTop() - marginLayoutParams2.topMargin;
                                    int bottom2 = childAt2.getBottom() + marginLayoutParams2.bottomMargin;
                                    int left = childAt2.getLeft() - marginLayoutParams2.leftMargin;
                                    drawable.setBounds(left, top2, this.b + left, bottom2);
                                    drawable.draw(c);
                                }
                                i2++;
                            }
                            return;
                        }
                        return;
                    }
                    while (i2 < childCount) {
                        if (i2 % 2 == 0) {
                            View childAt3 = parent.getChildAt(i2);
                            ViewGroup.LayoutParams layoutParams3 = childAt3.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                            int top3 = childAt3.getTop() - marginLayoutParams3.topMargin;
                            int bottom3 = childAt3.getBottom() + marginLayoutParams3.bottomMargin;
                            int right2 = childAt3.getRight() + marginLayoutParams3.rightMargin;
                            int i5 = this.b;
                            int i6 = right2 - i5;
                            drawable.setBounds(i6, top3, i5 + i6, bottom3);
                            drawable.draw(c);
                        }
                        if (i2 % 3 == 0) {
                            View childAt4 = parent.getChildAt(i2);
                            ViewGroup.LayoutParams layoutParams4 = childAt4.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                            int top4 = childAt4.getTop() - marginLayoutParams4.topMargin;
                            int bottom4 = childAt4.getBottom() + marginLayoutParams4.bottomMargin;
                            int left2 = childAt4.getLeft() - marginLayoutParams4.leftMargin;
                            drawable.setBounds(left2, top4, this.b + left2, bottom4);
                            drawable.draw(c);
                        }
                        i2++;
                    }
                    return;
                }
                while (i2 < childCount) {
                    if (i2 % 2 == 0) {
                        View childAt5 = parent.getChildAt(i2);
                        ViewGroup.LayoutParams layoutParams5 = childAt5.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        int top5 = childAt5.getTop() - marginLayoutParams5.topMargin;
                        int bottom5 = childAt5.getBottom() + marginLayoutParams5.bottomMargin;
                        int right3 = childAt5.getRight() + marginLayoutParams5.rightMargin;
                        int i7 = this.b;
                        int i8 = right3 - i7;
                        drawable.setBounds(i8, top5, i7 + i8, bottom5);
                        drawable.draw(c);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < childCount) {
                if (i2 % 2 == 0) {
                    View childAt6 = parent.getChildAt(i2);
                    ViewGroup.LayoutParams layoutParams6 = childAt6.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6;
                    int top6 = childAt6.getTop() - marginLayoutParams6.topMargin;
                    int bottom6 = childAt6.getBottom() + marginLayoutParams6.bottomMargin;
                    int right4 = childAt6.getRight() + marginLayoutParams6.rightMargin;
                    int i9 = this.b;
                    int i10 = right4 - i9;
                    drawable.setBounds(i10, top6, i9 + i10, bottom6);
                    drawable.draw(c);
                }
                if ((i2 - 1) % 2 == 0) {
                    View childAt7 = parent.getChildAt(i2);
                    ViewGroup.LayoutParams layoutParams7 = childAt7.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams7;
                    int top7 = childAt7.getTop() - marginLayoutParams7.topMargin;
                    int bottom7 = childAt7.getBottom() + marginLayoutParams7.bottomMargin;
                    int left3 = childAt7.getLeft() - marginLayoutParams7.leftMargin;
                    drawable.setBounds(left3, top7, this.b + left3, bottom7);
                    drawable.draw(c);
                }
                i2++;
            }
        }
    }
}
