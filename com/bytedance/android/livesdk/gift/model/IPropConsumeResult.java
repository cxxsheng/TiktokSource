package com.bytedance.android.livesdk.gift.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IPropConsumeResult extends FlexModel<IPropConsumeResult> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getComboCount();

    long getConsumeDiamonds();

    String getDescribe();

    IText getDisplayText();

    long getFanTicketCount();

    int getGiftCnt();

    long getGiftId();

    List<IGiftResultData> getGifts();

    long getGroupCount();

    long getGroupId();

    long getLeftDiamonds();

    String getLogId();

    String getMsgId();

    long getPropId();

    long getPropType();

    List<IProp> getProps();

    long getRepeatCount();

    String getTraceId();

    long isAwemeFreeGift();

    void setConsumeDiamonds(long j);

    void setDescribe(String str);

    void setDisplayText(IText iText);

    void setGiftCnt(int i);

    void setGiftId(long j);

    void setGroupId(long j);

    void setLogId(String str);

    void setMsgId(String str);

    void setPropId(long j);
}
