package com.bytedance.android.livesdk.gift.model;

import X.C0AJ7;
import X.C0AYD;
import X.C1649680svD;
import X.C2492009it;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IGift extends FlexModel<IGift>, IGiftBase, ILiteGiftProtocol {
    public static final C1649680svD Companion = new Object() { // from class: X.0svD
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    void enableDomainOpt(boolean z);

    void enableImageFormatOpt(boolean z);

    int getActionType();

    int getAfterSendAction();

    List<Long> getAssetIds();

    String getBannerScheme();

    int getBizType();

    C0AJ7 getComboHint();

    String getDescribe();

    int getDiamondCount();

    long getDuration();

    IImageModel getDynamicImgForSelected();

    ITalkRoomInteractEmoji getEmojiInteractResource();

    C0AYD getGiftBanner();

    GiftConfirmInfo getGiftConfirmInfo();

    long getGiftEndingTime();

    List<GiftGroupInfo> getGiftGroupList();

    GiftMsgBoard getGiftMsgBoard();

    GiftPreviewInfo getGiftPreviewInfo();

    int getGiftSource();

    IGiftTip getGiftTip();

    IGiftTouchLabel getGiftTouchLabel();

    C2492009it getGiftUnselectedBottomInfo();

    long getGoldenBeanCount();

    GoodsBizItem getGoodsBizItem();

    String getGrayAction();

    long getId();

    IImageModel getImage();

    int getItemType();

    IImageModel getLeftLogo();

    String getManual();

    int getMysteryShopStatus();

    String getName();

    long getNowTimeDiffSeconds();

    List<Long> getOptionalAssetIds();

    long getPrimaryEffectId();

    boolean getRepeat();

    long getReqExtraType();

    List<Long> getRequiredAssets();

    IImageModel getRightTopSelectedLabel();

    String getSchemeUrl();

    long getSelectedDynamicEffect();

    String getSortExtra();

    long getSortScore();

    Map<String, Long> getSpecialEffects();

    int getSweepLightCount();

    String getTopBarText();

    IImageModel getTopRightAvatar();

    long getTopicId();

    boolean getTrayDynamicImgFlippable();

    List<String> getTriggerWords();

    int getType();

    IImageModel getWebpImage();

    boolean isCnyGift();

    boolean isDisplayedOnPanel();

    boolean isDomainOptEnable();

    boolean isForFansClub();

    boolean isForFirstRecharge();

    boolean isForLinkMic();

    boolean isFreeDisplay();

    boolean isGray();

    boolean isHasSweepLight();

    boolean isRepeat();

    boolean isSupportLongPressCombo();

    boolean isTransformFromLiteGift();

    void setAfterSendAction(int i);

    void setAssetIds(List<Long> list);

    void setBannerScheme(String str);

    void setBizType(int i);

    void setComboHint(C0AJ7 c0aj7);

    void setDescribe(String str);

    void setDiamondCount(int i);

    void setDisplayedOnPanel(boolean z);

    void setDomainOptEnable(boolean z);

    void setDuration(long j);

    void setForFansClub(boolean z);

    void setForFirstRecharge(boolean z);

    void setFreeDisplay(boolean z);

    void setGiftEndingTime(long j);

    void setGiftGroupList(List<? extends GiftGroupInfo> list);

    void setGiftMsgBoard(GiftMsgBoard giftMsgBoard);

    void setGiftPreviewInfo(GiftPreviewInfo giftPreviewInfo);

    void setGiftSource(int i);

    void setHasSweepLight(boolean z);

    void setId(long j);

    void setImage(IImageModel iImageModel);

    void setItemType(int i);

    void setLeftLogo(IImageModel iImageModel);

    void setName(String str);

    void setNowTimeDiffSeconds(long j);

    void setOptionalAssetIds(List<Long> list);

    void setPrimaryEffectId(long j);

    void setRepeat(boolean z);

    void setReqExtraType(long j);

    void setSelectedDynamicEffect(long j);

    void setSortExtra(String str);

    void setSpecialEffects(Map<String, Long> map);

    void setTransformFromLiteGift(boolean z);

    void setTriggerWords(List<String> list);

    void setType(int i);

    void setWebpImage(IImageModel iImageModel);
}
