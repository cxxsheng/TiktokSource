package com.bytedance.android.ec.live.api.commerce.drawer;

import android.view.ViewGroup;

/* loaded from: classes49.dex */
public interface ILiveDoubleBallSwipeRefreshLayout {

    public interface OnRefreshListener {
        void onRefresh();
    }

    ViewGroup getView();

    boolean isRefreshing();

    void setEnabledPull(boolean z);

    void setOnRefreshListener(OnRefreshListener onRefreshListener);

    void setRefreshing(boolean z);
}
