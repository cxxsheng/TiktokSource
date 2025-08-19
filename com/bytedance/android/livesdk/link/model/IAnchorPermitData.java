package com.bytedance.android.livesdk.link.model;

import X.C267470ATm;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IAnchorPermitData extends InterfaceC21248217yn<IAnchorPermitDataBridge>, IAnchorPermitDataBridge {
    public static final C267470ATm Companion = C267470ATm.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IUserVersionInfo getApplyVersionInfo();

    long getChannelId();

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getFromUid();

    IAnchorLayoutInfo getLayoutInfo();

    long getLinkMicId();

    String getLinkMicIdStr();

    String getLynxData();

    IMultiChannelInfo getMultiChannelInfo();

    String getRtcExtInfo();

    String getToUid();
}
