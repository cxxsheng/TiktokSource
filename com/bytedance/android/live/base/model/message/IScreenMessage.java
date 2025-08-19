package com.bytedance.android.live.base.model.message;

import X.C07TF;
import X.InterfaceC21248217yn;
import android.text.Spannable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.data.ScreenOfficialCommentConfig;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface IScreenMessage extends FlexModel<IScreenMessage>, IChatMessage, IDanmakuRichTextMessage, IBaseLiveMessage, IPublicScreenMessage, IBaseInteractivityMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    long getApiSuccessTime();

    IImageModel getBackground();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    String getContent();

    ScreenChatMessageContentExt getContentExt();

    long getDanmakuReceiveTime();

    C07TF getEffect();

    long getEventTime();

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    /* synthetic */ long getMessageId();

    ScreenOfficialCommentConfig getOfficialCommentConfig();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    Spannable getRenderSpan();

    boolean getSendReview();

    long getStartSendTime();

    IBaseUser getUserInfo();

    boolean isLocalInsertMsg();

    boolean isOfficialDanmaku();

    boolean isSelfAndMock();

    boolean notShowInPublicScreen();

    void setApiSuccessTime(long j);

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setDanmakuReceiveTime(long j);

    void setSelfAndMock(boolean z);

    void setStartSendTime(long j);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
