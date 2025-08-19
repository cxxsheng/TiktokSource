package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC1479650oUy;

/* loaded from: classes39.dex */
public final class SmoothScrollEffect implements InterfaceC1479650oUy {
    public final int counterPosition;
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

    public SmoothScrollEffect(int i, int i2, int i3, int i4) {
        this.pagerPosition = i;
        this.position = i2;
        this.counterPosition = i3;
        this.topicPagerPosition = i4;
    }
}
