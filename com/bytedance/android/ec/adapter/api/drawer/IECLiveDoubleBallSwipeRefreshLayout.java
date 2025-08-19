package com.bytedance.android.ec.adapter.api.drawer;

import android.view.ViewGroup;

/* loaded from: classes49.dex */
public interface IECLiveDoubleBallSwipeRefreshLayout {

    public interface OnECRefreshListener {
        void onRefresh();
    }

    ViewGroup getView();

    boolean isRefreshing();

    void setEnabledPull(boolean z);

    void setOnRefreshListener(OnECRefreshListener onECRefreshListener);

    void setRefreshing(boolean z);
}
