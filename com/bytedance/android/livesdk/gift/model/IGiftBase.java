package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;

/* loaded from: classes27.dex */
public interface IGiftBase {
    IText getBottomText();

    int getDiamondCount();

    GiftPreviewInfo getGiftPreviewInfo();

    IGiftTip getGiftTip();

    long getId();

    IImageModel getImage();

    IImageModel getLeftLogo();

    String getName();

    int getType();

    boolean isDisplayedOnPanel();

    void setDiamondCount(int i);

    void setDisplayedOnPanel(boolean z);

    void setId(long j);

    void setImage(IImageModel iImageModel);

    void setLeftLogo(IImageModel iImageModel);

    void setName(String str);

    void setType(int i);
}
