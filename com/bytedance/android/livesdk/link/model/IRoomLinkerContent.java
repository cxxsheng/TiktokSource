package com.bytedance.android.livesdk.link.model;

import X.C0AUY;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRoomLinkerContent extends InterfaceC21248217yn<IRoomLinkerContentBridge>, IRoomLinkerContentBridge {
    public static final C0AUY Companion = C0AUY.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, X.C0C39
    /* synthetic */ List<IAnchorLinkUserBridge> getLinkedUsers();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge, X.C0C39
    /* synthetic */ int getRoomLinkSilenceStatus();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    /* synthetic */ long getVersion();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge
    /* synthetic */ long isGuestAnchorBackground();
}
