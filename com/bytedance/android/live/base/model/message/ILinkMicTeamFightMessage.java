package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.ss.ugc.live.sdk.message.data.IMessage;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ILinkMicTeamFightMessage extends FlexModel<ILinkMicTeamFightMessage>, IMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkMicTeamFightCreateContent getCreateContent();

    ILinkMicTeamFightFinishContent getFinishContent();

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    long getMessageId();

    int getMsgType();

    ILinkMicTeamFightInfo getTeamFightInfo();
}
