package com.bytedance.android.livesdk.interactivity.comment.view;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class ScaleAlphaLinearLayoutManager extends LinearLayoutManager {
    public RecyclerView a;
    public float b;
    public float c;
    public float d;
    public final float e;
    public final Lazy f;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        ((SnapHelper) this.f.getValue()).attachToRecyclerView(recyclerView);
        this.a = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleAlphaLinearLayoutManager(Context context) {
        super(context, 1, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 1.0f;
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(235));
    }

    public final void LJIILLIIL(View view) {
        float height;
        if (view != null) {
            getDecoratedMeasuredWidth(view);
            int decoratedMeasuredHeight = getDecoratedMeasuredHeight(view);
            getDecoratedLeft(view);
            getDecoratedRight(view);
            float decoratedTop = (getDecoratedTop(view) + getDecoratedBottom(view)) / 2.0f;
            if (this.a != null) {
                height = r0.getHeight() * 0.3f;
            } else {
                height = 0.0f;
            }
            float fFloatValue = ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(Math.abs(decoratedTop - height) / Math.abs((getHeight() / 2.0f) - (decoratedMeasuredHeight / 2.0f))), (ClosedFloatingPointRange<Float>) ((ClosedFloatingPointRange<Comparable>) RangesKt__RangesKt.rangeTo(0.0f, 1.0f)))).floatValue();
            float f = 1 - fFloatValue;
            float f2 = (this.c * f) + (this.b * fFloatValue);
            float f3 = (this.e * f) + (this.d * fFloatValue);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setAlpha(f3);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            if (getOrientation() != 1) {
                return 0;
            }
            int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                LJIILLIIL(getChildAt(i2));
            }
            return iScrollVerticallyBy;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.v.ScaleAlphaLinearLayoutManager", "com_bytedance_android_livesdk_interactivity_comment_view_ScaleAlphaLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void layoutDecorated(View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.layoutDecorated(child, i, i2, i3, i4);
        LJIILLIIL(child);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void layoutDecoratedWithMargins(View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.layoutDecoratedWithMargins(child, i, i2, i3, i4);
        LJIILLIIL(child);
    }
}
