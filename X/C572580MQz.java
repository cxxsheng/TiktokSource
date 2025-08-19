package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572580MQz extends RecyclerView.ItemDecoration {
    public final InterfaceC572550MQw<?> a;
    public final C572530MQu b;
    public final InterfaceC572560MQx c;
    public final C572460MQn d;
    public final InterfaceC572390MQg e;
    public final C572570MQy f;
    public final boolean g;
    public final SparseArray<Rect> h;
    public final Rect i;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        String strLJIIJJI;
        View viewLIZ;
        int i;
        int i2;
        int top;
        int left;
        int left2;
        int width;
        int i3;
        boolean z;
        int i4;
        int i5;
        int top2;
        int iMax;
        View viewLIZ2;
        int childAdapterPosition;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(canvas, parent, state);
        int childCount = parent.getChildCount();
        if (childCount > 0 && this.a.getItemCount() > 0) {
            int iLIZIZ = this.c.LIZIZ(parent);
            int i6 = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i6);
                int childAdapterPosition2 = parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (childAdapterPosition2 != -1 && (strLJIIJJI = this.a.LJIIJJI(childAdapterPosition2)) != null && strLJIIJJI.length() != 0 && (viewLIZ = this.e.LIZ(parent, childAdapterPosition2)) != null) {
                    if (this.g) {
                        C572570MQy c572570MQy = this.f;
                        int iLIZIZ2 = this.c.LIZIZ(parent);
                        C572460MQn c572460MQn = c572570MQy.LIZLLL;
                        Rect rect = c572570MQy.LJ;
                        c572460MQn.getClass();
                        C572460MQn.LIZ(rect, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        C572460MQn c572460MQn2 = c572570MQy.LIZLLL;
                        Rect rect2 = c572570MQy.LJFF;
                        c572460MQn2.getClass();
                        C572460MQn.LIZ(rect2, viewLIZ);
                        if (iLIZIZ2 == 1) {
                            left2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop();
                            width = viewLIZ.getHeight() + c572570MQy.LJFF.bottom;
                            i3 = c572570MQy.LJ.top;
                        } else {
                            left2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft();
                            width = viewLIZ.getWidth() + c572570MQy.LJFF.right;
                            i3 = c572570MQy.LJ.left;
                        }
                        if (left2 <= width + i3 && !c572570MQy.LIZ.LJIIJJI(childAdapterPosition2).isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                            if (this.f.LIZLLL(childAdapterPosition2, this.c.LIZ(parent))) {
                            }
                        }
                        Rect rect3 = this.h.get(childAdapterPosition2);
                        if (rect3 == null) {
                            rect3 = new Rect();
                            this.h.put(childAdapterPosition2, rect3);
                        }
                        C572570MQy c572570MQy2 = this.f;
                        int iLIZIZ3 = c572570MQy2.LIZIZ.LIZIZ(parent);
                        C572460MQn c572460MQn3 = c572570MQy2.LIZLLL;
                        Rect rect4 = c572570MQy2.LJ;
                        c572460MQn3.getClass();
                        C572460MQn.LIZ(rect4, viewLIZ);
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            i5 = marginLayoutParams.leftMargin;
                            i4 = marginLayoutParams.topMargin;
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        if (iLIZIZ3 == 1) {
                            iMax = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - i5) + c572570MQy2.LJ.left;
                            top2 = Math.max(((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() - i4) - viewLIZ.getHeight()) - c572570MQy2.LJ.bottom, C572570MQy.LIZJ(parent));
                        } else {
                            top2 = c572570MQy2.LJ.top + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() - i4);
                            iMax = Math.max(((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - i5) - viewLIZ.getWidth()) - c572570MQy2.LJ.right, C572570MQy.LIZIZ(parent));
                        }
                        rect3.set(iMax, top2, viewLIZ.getWidth() + iMax, viewLIZ.getHeight() + top2);
                        if (z && (childAdapterPosition = parent.getChildAdapterPosition((viewLIZ2 = c572570MQy2.LIZ(viewLIZ, parent)))) != -1) {
                            boolean zLIZ = c572570MQy2.LIZIZ.LIZ(parent);
                            if (childAdapterPosition > 0 && c572570MQy2.LIZLLL(childAdapterPosition, zLIZ)) {
                                View viewLIZ3 = c572570MQy2.LIZJ.LIZ(parent, childAdapterPosition);
                                C572460MQn c572460MQn4 = c572570MQy2.LIZLLL;
                                Rect rect5 = c572570MQy2.LJ;
                                c572460MQn4.getClass();
                                C572460MQn.LIZ(rect5, viewLIZ3);
                                C572460MQn c572460MQn5 = c572570MQy2.LIZLLL;
                                Rect rect6 = c572570MQy2.LJFF;
                                c572460MQn5.getClass();
                                C572460MQn.LIZ(rect6, viewLIZ);
                                if (c572570MQy2.LIZIZ.LIZIZ(parent) != 1 ? ((viewLIZ2.getLeft() - c572570MQy2.LJ.right) - viewLIZ3.getWidth()) - c572570MQy2.LJ.left < parent.getPaddingLeft() + viewLIZ.getRight() + c572570MQy2.LJFF.right : ((viewLIZ2.getTop() - c572570MQy2.LJ.bottom) - viewLIZ3.getHeight()) - c572570MQy2.LJ.top < parent.getPaddingTop() + viewLIZ.getBottom() + c572570MQy2.LJFF.bottom) {
                                    View viewLIZ4 = c572570MQy2.LIZ(viewLIZ, parent);
                                    View viewLIZ5 = c572570MQy2.LIZJ.LIZ(parent, parent.getChildAdapterPosition(viewLIZ4));
                                    int iLIZIZ4 = c572570MQy2.LIZIZ.LIZIZ(parent);
                                    C572460MQn c572460MQn6 = c572570MQy2.LIZLLL;
                                    Rect rect7 = c572570MQy2.LJ;
                                    c572460MQn6.getClass();
                                    C572460MQn.LIZ(rect7, viewLIZ5);
                                    C572460MQn c572460MQn7 = c572570MQy2.LIZLLL;
                                    Rect rect8 = c572570MQy2.LJFF;
                                    c572460MQn7.getClass();
                                    C572460MQn.LIZ(rect8, viewLIZ);
                                    if (iLIZIZ4 == 1) {
                                        int iLIZJ = C572570MQy.LIZJ(parent) + c572570MQy2.LJFF.bottom;
                                        int top3 = viewLIZ4.getTop() - viewLIZ5.getHeight();
                                        Rect rect9 = c572570MQy2.LJ;
                                        int height = (((top3 - rect9.bottom) - rect9.top) - viewLIZ.getHeight()) - iLIZJ;
                                        if (height < 0) {
                                            rect3.top += height;
                                        }
                                    } else {
                                        int iLIZIZ5 = C572570MQy.LIZIZ(parent) + c572570MQy2.LJFF.right;
                                        int left3 = viewLIZ4.getLeft() - viewLIZ5.getWidth();
                                        Rect rect10 = c572570MQy2.LJ;
                                        int width2 = (((left3 - rect10.right) - rect10.left) - viewLIZ.getWidth()) - iLIZIZ5;
                                        if (width2 < 0) {
                                            rect3.left += width2;
                                        }
                                    }
                                }
                            }
                        }
                        this.b.LIZ(parent, canvas, viewLIZ, rect3);
                        C572460MQn c572460MQn8 = this.d;
                        Rect rect11 = this.i;
                        c572460MQn8.getClass();
                        C572460MQn.LIZ(rect11, viewLIZ);
                        int top4 = viewLIZ.getTop() - this.i.top;
                        this.f.getClass();
                        if (Math.abs(top4 - C572570MQy.LIZJ(parent)) < UExKt.LIZIZ(1)) {
                            this.a.LLJI();
                        }
                    } else if (this.f.LIZLLL(childAdapterPosition2, this.c.LIZ(parent))) {
                        Rect rect12 = this.h.get(childAdapterPosition2);
                        if (rect12 == null) {
                            rect12 = new Rect();
                            this.h.put(childAdapterPosition2, rect12);
                        }
                        C572570MQy c572570MQy3 = this.f;
                        C572460MQn c572460MQn9 = c572570MQy3.LIZLLL;
                        Rect rect13 = c572570MQy3.LJ;
                        c572460MQn9.getClass();
                        C572460MQn.LIZ(rect13, viewLIZ);
                        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                            i2 = marginLayoutParams2.leftMargin;
                            i = marginLayoutParams2.topMargin;
                        } else {
                            i = 0;
                            i2 = 0;
                        }
                        if (iLIZIZ == 1) {
                            left = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - i2) + c572570MQy3.LJ.left;
                            top = ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() - i) - viewLIZ.getHeight()) - c572570MQy3.LJ.bottom;
                        } else {
                            top = c572570MQy3.LJ.top + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() - i);
                            left = ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - i2) - viewLIZ.getWidth()) - c572570MQy3.LJ.right;
                        }
                        rect12.set(left, top, viewLIZ.getWidth() + left, viewLIZ.getHeight() + top);
                        this.b.LIZ(parent, canvas, viewLIZ, rect12);
                    }
                }
                i6++;
            } while (i6 < childCount);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition != -1 && this.f.LIZLLL(childAdapterPosition, this.c.LIZ(parent)) && (viewLIZ = this.e.LIZ(parent, childAdapterPosition)) != null) {
            int iLIZIZ = this.c.LIZIZ(parent);
            C572460MQn c572460MQn = this.d;
            Rect rect = this.i;
            c572460MQn.getClass();
            C572460MQn.LIZ(rect, viewLIZ);
            if (iLIZIZ == 1) {
                int height = viewLIZ.getHeight();
                Rect rect2 = this.i;
                outRect.top = height + rect2.top + rect2.bottom;
            } else {
                int width = viewLIZ.getWidth();
                Rect rect3 = this.i;
                outRect.left = width + rect3.left + rect3.right;
            }
        }
    }

    public C572580MQz(C0MR7 adapter, C0MR0 orientationProvider, C572460MQn dimensionCalculator, C572530MQu headerRenderer, C572540MQv headerProvider, boolean z) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(orientationProvider, "orientationProvider");
        Intrinsics.checkNotNullParameter(dimensionCalculator, "dimensionCalculator");
        Intrinsics.checkNotNullParameter(headerRenderer, "headerRenderer");
        Intrinsics.checkNotNullParameter(headerProvider, "headerProvider");
        C572570MQy c572570MQy = new C572570MQy(adapter, headerProvider, orientationProvider, dimensionCalculator);
        this.a = adapter;
        this.b = headerRenderer;
        this.c = orientationProvider;
        this.d = dimensionCalculator;
        this.e = headerProvider;
        this.f = c572570MQy;
        this.g = z;
        this.h = new SparseArray<>();
        this.i = new Rect();
    }
}
