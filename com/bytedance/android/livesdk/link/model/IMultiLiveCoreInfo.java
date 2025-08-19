package com.bytedance.android.livesdk.link.model;

import X.C261350A5y;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiLiveCoreInfo extends InterfaceC21248217yn<IMultiLiveCoreInfoBridge>, IMultiLiveCoreInfoBridge {
    public static final C261350A5y Companion = C261350A5y.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    /* synthetic */ IMultiAnchorLinkmicLiveCoreInfoBridge getMultiAnchorLiveCoreInfo();

    int getScene();
}
