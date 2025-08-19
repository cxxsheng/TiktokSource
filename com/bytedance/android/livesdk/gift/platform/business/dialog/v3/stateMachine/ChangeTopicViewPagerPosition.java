package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ChangeTopicViewPagerPosition extends GiftUIAction {
    public final int parentPagerPosition;
    public final int topicPagerPosition;

    public final int getParentPagerPosition() {
        return this.parentPagerPosition;
    }

    public final int getTopicPagerPosition() {
        return this.topicPagerPosition;
    }

    public ChangeTopicViewPagerPosition(int i, int i2) {
        super(true, "ChangeViewPagerPosition");
        this.topicPagerPosition = i;
        this.parentPagerPosition = i2;
    }
}
