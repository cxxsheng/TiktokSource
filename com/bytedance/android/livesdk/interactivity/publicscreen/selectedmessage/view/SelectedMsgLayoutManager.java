package com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view;

import X.C1608010rq0;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SelectedMsgLayoutManager extends SmoothLinearLayoutManager {
    public int a;
    public final C1608010rq0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rq0] */
    public SelectedMsgLayoutManager(final Context context) {
        super(context, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UserPublishActiveness.INVALID_VALUE;
        this.b = new LinearSmoothScroller(context) { // from class: X.0rq0
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i) {
                return this.computeScrollVectorForPosition(i);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return this.msPerInch / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i) {
                return Math.min(this.a, super.calculateTimeForScrolling(i));
            }
        };
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        setTargetPosition(Math.max(0, i));
        startSmoothScroll(this.b);
    }
}
