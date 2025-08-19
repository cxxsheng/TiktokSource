package com.bytedance.android.livesdk.link.model;

import X.C262240A9j;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IOpenGameConfig extends InterfaceC21248217yn<IOpenGameConfigBridge>, IOpenGameConfigBridge {
    public static final C262240A9j Companion = C262240A9j.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
