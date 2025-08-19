package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IAudioChatMessage extends FlexModel<IAudioChatMessage>, IBaseLiveMessage, IBaseInteractivityMessage, IPublicScreenMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    long getAudioDuration();

    String getAudioPath();

    String getAudioUrl();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    /* synthetic */ String getChatContent();

    String getContent();

    String getMsgId();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    int getReadStatus();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    IText getRtfContent();

    int getSendStatus();

    IBaseUser getUserInfo();

    void isAnchorAsrResult(boolean z);

    boolean isAnchorAsrResult();

    void setAudioDuration(long j);

    void setAudioPath(String str);

    void setAudioUrl(String str);

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setContent(String str);

    void setMsgId(String str);

    void setReadStatus(int i);

    void setRtfContent(IText iText);

    void setSendStatus(int i);

    void setUserInfo(IBaseUser iBaseUser);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
