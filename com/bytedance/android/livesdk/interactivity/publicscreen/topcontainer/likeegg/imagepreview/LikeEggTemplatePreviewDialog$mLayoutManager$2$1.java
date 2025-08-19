package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class LikeEggTemplatePreviewDialog$mLayoutManager$2$1 extends LinearLayoutManager {
    public final /* synthetic */ Context a;

    public final void LJIILLIIL() {
        float width = getWidth() / 2.0f;
        float f = 0.9f * width;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                float fCoerceAtMost = ((RangesKt___RangesKt.coerceAtMost(f, Math.abs(width - ((getDecoratedRight(childAt) + getDecoratedLeft(childAt)) / 2.0f))) * (-0.11f)) / f) + 1.0f;
                childAt.setScaleX(fCoerceAtMost);
                childAt.setScaleY(fCoerceAtMost);
                childAt.setAlpha((float) ((fCoerceAtMost * 4.545454570084564d) + (1 - 4.545454570084564d)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeEggTemplatePreviewDialog$mLayoutManager$2$1(Context context) {
        super(context, 0, false);
        this.a = context;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context context = this.a;
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0rqP
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 0.25f;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            LJIILLIIL();
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.imagepreview.LikeEggTemplatePreviewDialog$mLayoutManager$2$1", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog$mLayoutManager$2$1_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }
}
