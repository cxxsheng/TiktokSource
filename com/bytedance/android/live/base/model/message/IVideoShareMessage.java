package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface IVideoShareMessage extends FlexModel<IVideoShareMessage>, IBaseLiveMessage, IChatMessage, IPublicScreenMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    long getItemId();

    String getItemIdStr();

    long getItemType();

    String getItemTypeStr();

    IPublicAreaCommon getPublicAreaCommon();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    String getTitle();

    IBaseUser getUserInfo();

    boolean isPin();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setBaseUser(IBaseUser iBaseUser);

    void setItemId(long j);

    void setItemIdStr(String str);

    void setItemType(long j);

    void setItemTypeStr(String str);

    void setPin(boolean z);

    void setTitle(String str);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
