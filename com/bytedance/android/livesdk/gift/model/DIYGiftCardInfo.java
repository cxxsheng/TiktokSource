package com.bytedance.android.livesdk.gift.model;

import X.C266730AQq;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface DIYGiftCardInfo extends FlexModel<DIYGiftCardInfo> {
    public static final C266730AQq Companion = C266730AQq.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getCardName();

    int getCardType();

    ComboHintInfo getComboHintInfo();

    long getConfigId();

    String getConfigIdStr();

    Map<Integer, IGiftTextInfo> getDefaultGiftTextMap();

    IImageModel getDynamicGiftIcon();

    long getEndTime();

    IImageModel getGiftCellIcon();

    IImageModel getGiftDescribeImg();

    int getGiftSelectedStyle();

    IImageModel getIconImg();

    String getLabelText();

    CardLockInfo getLockInfo();

    String getMainText();

    String getMainTextAfterSend();

    boolean getNotCache();

    Map<Integer, Long> getPageTypeToDefaultChoseActionMap();

    List<PluginInfo> getPluginsFlex();

    String getSendButtonText();

    boolean getShowRemindDot();

    long getStartTime();

    IImageModel getStatusIconImg();

    String getSubText();

    long getTotalDiamonds();

    long getUpdateTime();

    void setCardName(String str);

    void setConfigId(long j);

    void setConfigIdStr(String str);

    void setEndTime(long j);

    void setGiftCellIcon(IImageModel iImageModel);

    void setGiftDescribeImg(IImageModel iImageModel);

    void setIconImg(IImageModel iImageModel);

    void setLabelText(String str);

    void setLockInfo(CardLockInfo cardLockInfo);

    void setMainText(String str);

    void setMainTextAfterSend(String str);

    void setPageTypeToDefaultChoseActionMap(Map<Integer, Long> map);

    void setPluginsFlex(List<? extends PluginInfo> list);

    void setShowRemindDot(boolean z);

    void setStartTime(long j);

    void setStatusIconImg(IImageModel iImageModel);

    void setSubText(String str);

    void setTotalDiamonds(long j);

    void setUpdateTime(long j);
}
