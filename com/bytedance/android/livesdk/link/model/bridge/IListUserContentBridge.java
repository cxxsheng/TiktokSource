package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IListUserContentBridge extends FlexModel<IListUserContentBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IListUserLinkMicAudienceContentBridge getLinkMicAudienceContent();

    /* synthetic */ IListUserLinkmicContentBridge getLinkMicContent();

    void setLinkMicAudienceContent(IListUserLinkMicAudienceContentBridge iListUserLinkMicAudienceContentBridge);

    /* synthetic */ void setLinkMicContent(IListUserLinkmicContentBridge iListUserLinkmicContentBridge);
}
