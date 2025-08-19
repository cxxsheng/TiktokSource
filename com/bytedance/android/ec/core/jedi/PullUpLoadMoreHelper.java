package com.bytedance.android.ec.core.jedi;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PullUpLoadMoreHelper implements RecyclerView.OnItemTouchListener {
    public final Function0<Unit> loadMoreListener;
    public float mInitialTouchY;
    public boolean mReadyToInvoke;
    public final RecyclerView mRecyclerView;
    public final int mSlop;
    public boolean mWaitingToLoadMore;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
    }

    public final void setWaitingToLoadMore(boolean z) {
        this.mWaitingToLoadMore = z;
    }

    public PullUpLoadMoreHelper(RecyclerView recyclerView, Function0<Unit> function0) {
        this.mRecyclerView = recyclerView;
        this.loadMoreListener = function0;
        Intrinsics.checkNotNull(recyclerView);
        this.mSlop = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
        recyclerView.addOnItemTouchListener(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent event) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.mInitialTouchY = event.getY();
            this.mReadyToInvoke = true;
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null && this.mWaitingToLoadMore && this.mReadyToInvoke && !recyclerView2.canScrollVertically(1) && this.mInitialTouchY - event.getY() > this.mSlop) {
            Function0<Unit> function0 = this.loadMoreListener;
            if (function0 != null) {
                function0.invoke();
            }
            this.mWaitingToLoadMore = false;
            this.mReadyToInvoke = false;
        }
        return false;
    }
}
