package com.bytedance.android.livesdk.gift.model;

import X.C0AXN;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ILiteGift extends FlexModel<ILiteGift> {
    public static final C0AXN Companion = C0AXN.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAfterSendAction();

    List<Long> getAssetIds();

    String getBannerScheme();

    int getBizType();

    boolean getCombo();

    String getDescribe();

    int getDiamondCount();

    boolean getDisableWishList();

    long getDuration();

    String getEventName();

    boolean getForFirstRecharge();

    long getGiftEndingTime();

    List<GiftGroupInfo> getGiftGroupList();

    IGiftImage getGiftImage();

    GiftMsgBoard getGiftMsgBoard();

    GiftPreviewInfo getGiftPreviewInfo();

    int getGiftSource();

    long getId();

    IGiftImage getLeftLogoGiftImage();

    String getName();

    List<Long> getOptionalAssetIds();

    long getPrimaryEffectId();

    long getReqExtraType();

    long getSelectedDynamicEffect();

    String getSortExtra();

    Map<String, Long> getSpecialEffects();

    List<String> getTriggerWords();

    int getType();

    IGiftImage getWebpGiftImage();

    boolean isDisplayedOnPanel();

    boolean isForFansClub();
}
