package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import X.InterfaceC2424709Vi;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IRoomMessage extends FlexModel<IRoomMessage>, IBaseLiveMessage, IPinMessage, IPublicScreenMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    String getBizScene();

    String getContent();

    boolean getForcedGuarantee();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    InterfaceC2424709Vi getRoomMessageExtra();

    int getRoomMessageType();

    boolean getSupprotLandscape();

    boolean getSystemTopMsg();

    boolean isGiftTypeMessage();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setBizScene(String str);

    void setContent(String str);

    void setForcedGuarantee(boolean z);

    void setRoomMessageType(int i);

    void setSupprotLandscape(boolean z);

    void setSystemTopMsg(boolean z);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
