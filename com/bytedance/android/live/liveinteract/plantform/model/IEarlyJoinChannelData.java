package com.bytedance.android.live.liveinteract.plantform.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IEarlyJoinChannelData extends FlexModel<IEarlyJoinChannelData>, Serializable {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getAlreadyJoinChannel();

    IJoinChannelResult getJoinChannelResp();

    void setAlreadyJoinChannel(boolean z);

    void setJoinChannelResp(IJoinChannelResult iJoinChannelResult);
}
