package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface ICommonMessageData extends FlexModel<ICommonMessageData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAnchorFoldDuration();

    long getAnchorFoldType();

    long getAnchorFoldTypeV2();

    long getChannelId();

    long getCreateTime();

    String getDescribe();

    long getDiffSei2absSecond();

    IText getDisplayText();

    long getFoldType();

    String getLogId();

    long getMessageId();

    String getMethod();

    int getMonitor();

    String getMsgProcessFilterK();

    String getMsgProcessFilterV();

    long getPriorityScore();

    long getRandomDispatchMs();

    long getRoomId();

    IBaseUser getUser();

    boolean isDispatch();

    void setChannelId(long j);

    void setCreateTime(long j);

    void setDescribe(String str);

    void setDisplayText(IText iText);

    void setMessageId(long j);

    void setMethod(String str);

    void setRoomId(long j);

    void setShowMsg(boolean z);

    boolean supportDisplayText();
}
