package com.bytedance.android.livesdk.chatroom.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IApplyResult extends FlexModel<IApplyResult> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAutoJoin();

    boolean getAutoJoinFull();

    IText getDisplayText();

    IEarlyInitRtcInfo getEarlyInitRtInfo();

    long getLinkMicId();

    String getLinkMicIdStr();

    int getLinkType();

    String getLinkerSessionId();

    IMicPosTagInfo getMicPosTagInfo();

    String getPrompts();

    int getSilenceStatus();

    String getSubRtcToken();

    int getVendor();

    long getWaitingListOffset();

    void setAutoJoin(boolean z);

    void setAutoJoinFull(boolean z);

    void setDisplayText(IText iText);

    void setEarlyInitRtInfo(IEarlyInitRtcInfo iEarlyInitRtcInfo);

    void setLinkMicId(long j);

    void setLinkMicIdStr(String str);

    void setLinkType(int i);

    void setLinkerSessionId(String str);

    void setMicPosTagInfo(IMicPosTagInfo iMicPosTagInfo);

    void setPrompts(String str);

    void setSilenceStatus(int i);

    void setSubRtcToken(String str);

    void setVendor(int i);

    void setWaitingListOffset(long j);
}
