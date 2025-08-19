package com.bytedance.android.livesdk.link.model;

import X.C2526309oQ;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorGameRoleInfo extends InterfaceC21248217yn<IAnchorGameRoleBridge>, IAnchorGameRoleBridge {
    public static final C2526309oQ Companion = C2526309oQ.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
