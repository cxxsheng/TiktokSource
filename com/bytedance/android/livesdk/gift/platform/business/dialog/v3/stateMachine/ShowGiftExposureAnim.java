package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC1479650oUy;
import com.bytedance.android.live.api.IImageModel;

/* loaded from: classes39.dex */
public final class ShowGiftExposureAnim implements InterfaceC1479650oUy {
    public final IImageModel anim;
    public final int counterPosition;
    public final int pagerPosition;
    public final int position;
    public final int topicPagerPosition;

    public final IImageModel getAnim() {
        return this.anim;
    }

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

    public ShowGiftExposureAnim(int i, int i2, IImageModel iImageModel, int i3, int i4) {
        this.pagerPosition = i;
        this.position = i2;
        this.anim = iImageModel;
        this.counterPosition = i3;
        this.topicPagerPosition = i4;
    }
}
