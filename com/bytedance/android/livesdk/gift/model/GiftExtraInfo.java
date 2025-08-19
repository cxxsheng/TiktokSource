package com.bytedance.android.livesdk.gift.model;

import X.C264940AJt;
import X.InterfaceC1413640mmV;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface GiftExtraInfo extends FlexModel<GiftExtraInfo>, InterfaceC1413640mmV {
    public static final C264940AJt Companion = C264940AJt.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBannerGiftInfo();

    IGiftBottomLabel getBottomLabel();

    ComboHintInfo getComboHintInfo();

    DIYGiftToolbarInfo getDiyGiftToolbarInfo();

    List<IGiftBuffInfo> getGiftBuffInfos();

    IGiftExposureAnimInfo getGiftExposureAnimInfo();

    String getGiftHonorLevelUrl();

    long getGiftId();

    IGiftMarketingInfo getGiftMarketingInfo();

    int getGiftPlayNowStrategy();

    int getGiftSelectedStyle();

    String getMetaInfo();

    SeriesGiftsInfo getSeriesGift();

    boolean getShowComboTray();

    SubscribeGiftPackInfo getSubscribeGiftPackInfo();
}
