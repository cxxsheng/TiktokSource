package com.bytedance.android.livesdk.link.model.bridge;

import X.C259900A0j;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IChorusMessageBridge extends FlexModel<IChorusMessageBridge> {
    public static final C259900A0j Companion = new Object() { // from class: X.0A0j
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ ICloseChorusContentBridge getCloseChorusContent();

    /* synthetic */ int getMsgType();

    /* synthetic */ IOpenChorusContentBridge getOpenChorusContent();
}
