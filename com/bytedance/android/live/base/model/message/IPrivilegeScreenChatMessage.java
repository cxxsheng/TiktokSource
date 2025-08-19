package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface IPrivilegeScreenChatMessage extends FlexModel<IPrivilegeScreenChatMessage>, IBaseLiveMessage, IPublicScreenMessage, IBaseInteractivityMessage, IChatMessage, IRichTextMessage, IDanmakuRichTextMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    long getApiSuccessTime();

    Drawable getBadgeDrawable();

    int getBadgeHeight();

    int getBadgeWidth();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    String getContent();

    long getDanmakuReceiveTime();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    Spannable getRenderSpan();

    int getSkin();

    long getStartSendTime();

    long getStyle();

    IBaseUser getUser();

    boolean isLocalInsertMsg();

    boolean isSelfAndMock();

    void setApiSuccessTime(long j);

    void setBadgeDrawable(Drawable drawable);

    void setBadgeHeight(int i);

    void setBadgeWidth(int i);

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setContent(String str);

    void setDanmakuReceiveTime(long j);

    void setSelfAndMock(boolean z);

    void setSkin(int i);

    void setStartSendTime(long j);

    void setStyle(long j);

    void setUser(IBaseUser iBaseUser);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
