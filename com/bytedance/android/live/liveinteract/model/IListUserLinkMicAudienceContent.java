package com.bytedance.android.live.liveinteract.model;

import X.C0A5C;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IListUserLinkMicAudienceContent extends InterfaceC21248217yn<IListUserLinkMicAudienceContentBridge>, IListUserLinkMicAudienceContentBridge {
    public static final C0A5C Companion = C0A5C.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
