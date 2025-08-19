package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnClickGiftPanelIconKeyUp extends GiftUIAction {
    public final int counterPosition;
    public final boolean isSearch;
    public final int position;
    public final int positionX;
    public final int positionY;
    public final int topicPagerPosition;

    public final int getCounterPosition() {
        return this.counterPosition;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getPositionX() {
        return this.positionX;
    }

    public final int getPositionY() {
        return this.positionY;
    }

    public final int getTopicPagerPosition() {
        return this.topicPagerPosition;
    }

    public final boolean isSearch() {
        return this.isSearch;
    }

    public OnClickGiftPanelIconKeyUp(int i, int i2, int i3, int i4, int i5, boolean z) {
        super(true, "OnClickGiftPanelIconKeyUp");
        this.position = i;
        this.positionX = i2;
        this.positionY = i3;
        this.counterPosition = i4;
        this.topicPagerPosition = i5;
        this.isSearch = z;
    }
}
