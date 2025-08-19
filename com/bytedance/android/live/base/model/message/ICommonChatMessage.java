package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface ICommonChatMessage extends FlexModel<ICommonChatMessage>, IChatMessage, IBaseLiveMessage, IBaseInteractivityMessage, IRichTextMessage, IPinMessage, IPublicScreenMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    long getAgreeMsgId();

    IImageModel getBackground();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    long getChatId();

    long getChatSource();

    String getContent();

    long getDanmakuReceiveTime();

    long getEventTime();

    IImageModel getGiftImage();

    long getHttpSuccessTimestamps();

    ILandscapeAreaCommonIm getLandscapeAreaCommon();

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    /* synthetic */ long getMessageId();

    String getMsgId();

    int getPriorityLevel();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    IText getRichDisplayText();

    IBaseUser getUserInfo();

    IImageModel getUserLabel();

    int individualChatPriority();

    boolean intercomHideUserCard();

    boolean isFirstFetchShowMessage();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    boolean isFromOtherIntercomRoom();

    boolean isHighPriority();

    boolean isHotChat();

    boolean isLowPriority();

    void isSelfClickSend(boolean z);

    boolean isSelfClickSend();

    boolean isSelfSendFake();

    boolean isSendReview();

    boolean isVisibleToSender();

    void setBackground(IImageModel iImageModel);

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setChatId(long j);

    void setContent(String str);

    void setDanmakuReceiveTime(long j);

    void setFirstFetchShowMessage(boolean z);

    void setFullScreenTextColor(String str);

    void setGiftImage(IImageModel iImageModel);

    void setHttpSuccessTimestamps(long j);

    void setLandscapeAreaCommon(ILandscapeAreaCommonIm iLandscapeAreaCommonIm);

    void setMsgId(String str);

    void setPublicAreaCommon(IPublicAreaCommon iPublicAreaCommon);

    void setRichDisplayText(IText iText);

    void setSelfSendFake(boolean z);

    void setStartSendTime(long j);

    void setUserInfo(IBaseUser iBaseUser);

    long startSendTime();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
