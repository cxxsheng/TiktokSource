package com.bytedance.android.livesdk.link.model;

import X.C0AAS;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicMediaInfo extends InterfaceC21248217yn<ILinkmicMediaInfoBridge>, ILinkmicMediaInfoBridge {
    public static final C0AAS Companion = C0AAS.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    String getLinkMicIdStr();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    IMultiLiveCoreInfo getMultiLiveCoreInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    /* synthetic */ IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    IMultiRtcInfoBridge getMultiRtcInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge
    String getRtcExtInfo();
}
