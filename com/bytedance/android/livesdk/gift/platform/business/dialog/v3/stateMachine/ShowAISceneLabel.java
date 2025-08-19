package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC1479650oUy;
import com.bytedance.android.live.api.IImageModel;

/* loaded from: classes39.dex */
public final class ShowAISceneLabel implements InterfaceC1479650oUy {
    public final int pagerPosition;
    public final int position;
    public final IImageModel showImage;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public final int getPosition() {
        return this.position;
    }

    public final IImageModel getShowImage() {
        return this.showImage;
    }

    public ShowAISceneLabel(int i, int i2, IImageModel iImageModel) {
        this.pagerPosition = i;
        this.position = i2;
        this.showImage = iImageModel;
    }
}
