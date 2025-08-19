package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class TryLoadMoreAction extends GiftUIAction {
    public final int pageType;
    public final long selectedTopicId;

    public final int getPageType() {
        return this.pageType;
    }

    public final long getSelectedTopicId() {
        return this.selectedTopicId;
    }

    public TryLoadMoreAction(int i, long j) {
        super(true, "TryLoadMoreAction");
        this.pageType = i;
        this.selectedTopicId = j;
    }
}
