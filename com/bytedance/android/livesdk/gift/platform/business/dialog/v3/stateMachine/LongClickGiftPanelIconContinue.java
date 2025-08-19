package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1644440sml;
import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import kotlin.jvm.internal.Intrinsics;

@TraceExclude
/* loaded from: classes39.dex */
public final class LongClickGiftPanelIconContinue extends GiftUIAction {
    public final int counterPosition;
    public final boolean isSearch;
    public final int position;
    public final int positionX;
    public final int positionY;
    public final C1644440sml showInfo;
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
    public LongClickGiftPanelIconContinue(int i, int i2, int i3, int i4, int i5, C1644440sml showInfo, boolean z) {
        super(true, "LongClickGiftPanelIconContinue");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.position = i;
        this.positionX = i2;
        this.positionY = i3;
        this.counterPosition = i4;
        this.topicPagerPosition = i5;
        this.showInfo = showInfo;
        this.isSearch = z;
    }
}
