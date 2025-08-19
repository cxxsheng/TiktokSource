package com.bytedance.android.livesdk.feedback.view.model;

import com.bytedance.android.live.base.model.feed.FeedItem;

/* loaded from: classes23.dex */
public final class RemoveItemInfo {
    public final FeedItem LIZ;

    public final FeedItem getFeedItem() {
        return this.LIZ;
    }

    public RemoveItemInfo(FeedItem feedItem) {
        this.LIZ = feedItem;
    }
}
