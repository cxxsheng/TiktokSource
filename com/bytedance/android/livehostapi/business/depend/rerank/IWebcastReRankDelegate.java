package com.bytedance.android.livehostapi.business.depend.rerank;

/* loaded from: classes52.dex */
public interface IWebcastReRankDelegate {
    ILiveReRankCommonDelegate getLiveReRankCommonDelegate();

    IReRankWebcastRoomFragmentPanel getPanelRef();

    double[] getVisibleStatus();

    void initPanel(IReRankWebcastRoomFragmentPanel iReRankWebcastRoomFragmentPanel, WebcastReRankRoomConfig webcastReRankRoomConfig);

    void onDestroy();

    void onLiveHolderSelected(int i, boolean z);

    void onLiveHolderUnSelected(int i);

    void onLoadMore();

    void onPause();

    void onPullToRefresh();

    void onRecordAttachedViewHolder(int i);

    void onResume();

    void onShouldLogAdGapInfo();
}
