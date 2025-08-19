package com.bytedance.android.ec.core.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NoneSymmetryDecoration extends RecyclerView.ItemDecoration {
    public int bottom;
    public final float bottomPadding;
    public final Context context;
    public int edge;
    public final Function1<View, Boolean> exceptView;
    public final float leftPadding;
    public int middle;
    public final float rightPadding;
    public int top;
    public final float topPadding;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        this.top = (int) UIUtils.dip2Px(this.context, this.topPadding);
        this.bottom = (int) UIUtils.dip2Px(this.context, this.bottomPadding);
        this.edge = (int) UIUtils.dip2Px(this.context, this.leftPadding);
        this.middle = (int) UIUtils.dip2Px(this.context, this.rightPadding);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        if (this.exceptView.invoke(view).booleanValue()) {
            return;
        }
        if (layoutParams2.getSpanIndex() % 2 == 0) {
            outRect.left = this.edge;
            outRect.right = this.middle;
        } else {
            outRect.left = this.middle;
            outRect.right = this.edge;
        }
        outRect.top = this.top;
        outRect.bottom = this.bottom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoneSymmetryDecoration(Context context, float f, float f2, float f3, float f4, Function1<? super View, Boolean> exceptView) {
        Intrinsics.checkNotNullParameter(exceptView, "exceptView");
        this.context = context;
        this.leftPadding = f;
        this.rightPadding = f2;
        this.topPadding = f3;
        this.bottomPadding = f4;
        this.exceptView = exceptView;
    }
}
