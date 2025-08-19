package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.api.IImageModel;
import java.util.List;
import java.util.Map;

/* loaded from: classes27.dex */
public interface ILiteGiftProtocol {
    int getAfterSendAction();

    List<Long> getAssetIds();

    String getBannerScheme();

    String getDescribe();

    int getDiamondCount();

    long getDuration();

    long getGiftEndingTime();

    List<GiftGroupInfo> getGiftGroupList();

    GiftPreviewInfo getGiftPreviewInfo();

    long getId();

    IImageModel getImage();

    IImageModel getLeftLogo();

    String getLiveUserPngInfo();

    String getName();

    long getPrimaryEffectId();

    boolean getRepeat();

    String getSortExtra();

    Map<String, Long> getSpecialEffects();

    List<String> getTriggerWords();

    int getType();

    IImageModel getWebpImage();

    boolean isDisplayedOnPanel();

    boolean isForFansClub();

    boolean isForFirstRecharge();
}
