package com.bytedance.android.livesdk.gift.model;

import X.C0AJ7;
import X.C0AJI;
import X.C21233617wR;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ISendGiftResult extends FlexModel<ISendGiftResult> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorGiftData getAnchorGift();

    C21233617wR getCalmPeriod();

    int getClientGiftSource();

    long getComboCount();

    C0AJ7 getComboHint();

    String getComment();

    long getConsumeDiamonds();

    int getCount();

    String getDescribe();

    IText getDisplayText();

    String getDiyItemInfo();

    DSAlertInfo getDsAlertInfo();

    ExtraEffectInfo getExtraEffectInfo();

    long getFanTicketCount();

    long getForceDisplayEffects();

    IGift getGift();

    int getGiftCnt();

    long getGiftId();

    List<IGiftResultData> getGifts();

    long getGroupCount();

    long getGroupId();

    long getLeftDiamonds();

    String getLogId();

    long getMsgId();

    List<Long> getMsgIdList();

    int getMultiSendEffectLevel();

    int getMultiSendSuccessCount();

    String getMultiSendToUserId();

    C0AJI getNextSendParams();

    IPetEffectInfo getPetEffectInfo();

    ProfitCheckConfig getProfitCheckConfig();

    IProp getProp();

    long getPropId();

    long getPropType();

    List<IProp> getProps();

    long getRepeatCount();

    int getReqIndex();

    long getRoomFanTicketCount();

    long getSendGiftTime();

    SendTogetherInfo getSendTogetherInfo();

    int getSendType();

    List<SeriesPlayGiftData> getSeriesGiftData();

    List<String> getToUserIds();

    String getTraceId();

    void setAnchorGift(IAnchorGiftData iAnchorGiftData);

    void setCalmPeriod(C21233617wR c21233617wR);

    void setClientGiftSource(int i);

    void setComboCount(long j);

    void setComment(String str);

    void setConsumeDiamonds(long j);

    void setDescribe(String str);

    void setDisplayText(IText iText);

    void setExtraEffectInfo(ExtraEffectInfo extraEffectInfo);

    void setFanTicketCount(long j);

    void setForceDisplayEffects(long j);

    void setGift(IGift iGift);

    void setGiftCnt(int i);

    void setGiftId(long j);

    void setGifts(List<? extends IGiftResultData> list);

    void setGroupCount(long j);

    void setGroupId(long j);

    void setLeftDiamonds(long j);

    void setLogId(String str);

    void setMsgId(long j);

    void setMultiSendEffectLevel(int i);

    void setNextSendParams(C0AJI c0aji);

    void setPetEffectInfo(IPetEffectInfo iPetEffectInfo);

    void setProfitCheckConfig(ProfitCheckConfig profitCheckConfig);

    void setProp(IProp iProp);

    void setPropId(long j);

    void setPropType(long j);

    void setProps(List<? extends IProp> list);

    void setRepeatCount(long j);

    void setReqIndex(int i);

    void setSendGiftTime(long j);

    void setSendTogetherInfo(SendTogetherInfo sendTogetherInfo);

    void setSendType(int i);

    void setSeriesGiftData(List<? extends SeriesPlayGiftData> list);

    void setToUserIds(List<String> list);

    void setTraceId(String str);
}
