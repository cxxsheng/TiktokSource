package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnGiftAnimShakeFinish extends GiftUIAction {
    public final int counterPosition;
    public final boolean isSearch;
    public final int pagerPosition;
    public final int position;
    public final int topicPagerPosition;

    public final int getCounterPosition() {
        return this.counterPosition;
    }

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getTopicPagerPosition() {
        return this.topicPagerPosition;
    }

    public final boolean isSearch() {
        return this.isSearch;
    }

    public OnGiftAnimShakeFinish(int i, int i2, int i3, int i4, boolean z) {
        super(true, "OnGiftAnimShakeFinish");
        this.pagerPosition = i;
        this.position = i2;
        this.counterPosition = i3;
        this.topicPagerPosition = i4;
        this.isSearch = z;
    }
}
