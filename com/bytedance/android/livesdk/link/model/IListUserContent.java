package com.bytedance.android.livesdk.link.model;

import X.C267200ASl;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IListUserContent extends InterfaceC21248217yn<IListUserContentBridge>, IListUserContentBridge {
    public static final C267200ASl Companion = C267200ASl.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    /* synthetic */ IListUserLinkmicContentBridge getLinkMicContent();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge
    /* synthetic */ void setLinkMicContent(IListUserLinkmicContentBridge iListUserLinkmicContentBridge);
}
