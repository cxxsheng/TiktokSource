package com.bytedance.android.livehostapi.business.depend.rerank;

/* loaded from: classes52.dex */
public interface ILiveReRankService {
    IWebcastReRankDelegate getDelegate();

    String getRecentItems();

    void updateLastServerSideParam(String str);

    void updateUserSideParam(String str);
}
