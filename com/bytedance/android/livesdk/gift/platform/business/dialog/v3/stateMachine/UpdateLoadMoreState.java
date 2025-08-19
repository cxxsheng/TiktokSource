package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class UpdateLoadMoreState extends GiftRepoAction {
    public final boolean isLoading;
    public final int pageType;
    public final Long topicId;

    public final int getPageType() {
        return this.pageType;
    }

    public final Long getTopicId() {
        return this.topicId;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public UpdateLoadMoreState(boolean z, int i, Long l) {
        super("UpdateLoadMoreState");
        this.isLoading = z;
        this.pageType = i;
        this.topicId = l;
    }
}
