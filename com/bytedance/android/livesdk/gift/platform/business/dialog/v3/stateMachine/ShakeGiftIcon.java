package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC1479650oUy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ShakeGiftIcon implements InterfaceC1479650oUy {
    public final int counterPosition;
    public final int pagerPosition;
    public final int position;
    public final String toastText;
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

    public final String getToastText() {
        return this.toastText;
    }

    public final int getTopicPagerPosition() {
        return this.topicPagerPosition;
    }

    public ShakeGiftIcon(int i, int i2, String toastText, int i3, int i4) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        this.pagerPosition = i;
        this.position = i2;
        this.toastText = toastText;
        this.counterPosition = i3;
        this.topicPagerPosition = i4;
    }
}
