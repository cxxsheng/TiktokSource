package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerInviteContentBridge extends FlexModel<ILinkerInviteContentBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ int getInviteSource();

    /* synthetic */ List<IAnchorLinkUserBridge> getInviteeFollowUsers();

    /* synthetic */ List<IAnchorLinkUserBridge> getInviterUsers();

    /* synthetic */ boolean getInviterWithAudience();

    String get_fromUid();

    String get_secFromUid();
}
