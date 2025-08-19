package com.bytedance.android.livesdk.link.model;

import X.C0A6L;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerEnterContent extends InterfaceC21248217yn<ILinkerEnterContentBridge>, ILinkerEnterContentBridge {
    public static final C0A6L Companion = C0A6L.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ int getApplyType();

    boolean getBattleDisplayEntrance();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    ILinkIconConfig getLinkIconConfig();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ List<IAnchorLinkUserBridge> getLinkUsers();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    ILinkmicUIConfig getUiConfig();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ long getVersion();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ void setApplyType(int i);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ void setLinkUsers(List<? extends IAnchorLinkUserBridge> list);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ void setLinkerContentMap(Map<Long, ? extends IRoomLinkerContentBridge> map);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge
    /* synthetic */ void setVersion(long j);
}
