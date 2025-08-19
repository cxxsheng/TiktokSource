package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1644440sml;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LongClickGiftPanelIcon extends GiftUIAction {
    public final int counterPosition;
    public final boolean isSearch;
    public final int listPagerPosition;
    public final int position;
    public final int positionX;
    public final int positionY;
    public final C1644440sml showInfo;
    public final int topicPagerPosition;

    public final int getCounterPosition() {
        return this.counterPosition;
    }

    public final int getListPagerPosition() {
        return this.listPagerPosition;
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

    public final C1644440sml getShowInfo() {
        return this.showInfo;
    }

    public final int getTopicPagerPosition() {
        return this.topicPagerPosition;
    }

    public final boolean isSearch() {
        return this.isSearch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongClickGiftPanelIcon(int i, int i2, int i3, int i4, int i5, int i6, C1644440sml showInfo, boolean z) {
        super(true, "LongClickGiftPanelIcon");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.position = i;
        this.listPagerPosition = i2;
        this.positionX = i3;
        this.positionY = i4;
        this.counterPosition = i5;
        this.topicPagerPosition = i6;
        this.showInfo = showInfo;
        this.isSearch = z;
    }
}
