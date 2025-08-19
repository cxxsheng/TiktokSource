package com.bytedance.android.livesdk.link.model;

import X.C0AUV;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorLinkUser extends InterfaceC21248217yn<IAnchorLinkUserBridge>, IPkLinkUserInfo, IAnchorLinkUserBridge {
    public static final C0AUV Companion = C0AUV.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ IListUserContentBridge getContent();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ String getExtra();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ long getLinkMicId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ String getLinkMicIdStr();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ String getLinkMicUniqueIdStr();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ long getMcStatus();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ long getModifyTime();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ int getRoleType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ int getSilenceStatus();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ int getStatus();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ int getUserPosition();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ long isBackground();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setBackground(long j);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setContent(IListUserContentBridge iListUserContentBridge);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setExtra(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setLinkMicIdStr(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setLinkMicUniqueIdStr(String str);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setLinkType(int i);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setMcStatus(long j);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setModifyTime(long j);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setRoleType(int i);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setSilenceStatus(int i);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setStatus(int i);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setUser(IBaseUser iBaseUser);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    /* synthetic */ void setUserPosition(int i);
}
