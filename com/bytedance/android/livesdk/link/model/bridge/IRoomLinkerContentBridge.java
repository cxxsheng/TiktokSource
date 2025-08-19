package com.bytedance.android.livesdk.link.model.bridge;

import X.C0C39;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IRoomLinkerContentBridge extends FlexModel<IRoomLinkerContentBridge>, C0C39 {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAnchorIdString();

    /* synthetic */ List<IAnchorLinkUserBridge> getLinkedUsers();

    long getLiveRoomMode();

    long getMVersion();

    /* synthetic */ int getRoomLinkSilenceStatus();

    /* synthetic */ long getVersion();

    /* synthetic */ long isGuestAnchorBackground();
}
