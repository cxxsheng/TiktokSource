package com.bytedance.android.livesdk.interactivity.service.model;

import X.C0AC8;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ICommunityRoomAuthStatus extends InterfaceC21248217yn<IRoomAuthStatus>, IRoomAuthStatus {
    public static final C0AC8 Companion = C0AC8.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAudioChatToText();

    long getEnableAudioComment();

    long getEnableChatMention();

    long getEnableChatReply();

    long getEnableEmojiExpose();

    long getFixedChat();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getMyLiveEntrance();

    long getWordAssociation();

    void setAudioChatToText(long j);

    void setEnableAudioComment(long j);

    void setEnableChatMention(long j);

    void setEnableChatReply(long j);

    void setEnableEmojiExpose(long j);

    void setFixedChat(long j);

    void setMyLiveEntrance(long j);

    void setWordAssociation(long j);
}
