package com.bytedance.android.livehostapi.business.depend.rerank;

import com.bytedance.android.live.base.model.feed.FeedItem;

/* loaded from: classes36.dex */
public interface ILiveReRankCommonDelegate {
    int getCustomFeedCount();

    int getHideFeedCount();

    int getLiveRoomType(FeedItem feedItem);
}
