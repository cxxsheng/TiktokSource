package com.bytedance.android.livesdk.link.model;

import X.C267480ATn;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorApplyDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorApplyData extends InterfaceC21248217yn<IAnchorApplyDataBridge>, IAnchorApplyDataBridge {
    public static final C267480ATn Companion = C267480ATn.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorApplyDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorApplyDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getLinkmicId();

    String getLynxData();

    IMultiChannelInfo getMultiChannelInfo();

    IMultiLiveCoreInfo getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    IPreRtcInfo getPreRtcInfo();

    String getSignExtra();

    int getVendor();

    IUserVersionInfo getVersionInfo();

    long getWaitSec();

    void setLinkmicId(String str);

    void setMultiChannelInfo(IMultiChannelInfo iMultiChannelInfo);

    void setMultiLiveCoreInfo(IMultiLiveCoreInfo iMultiLiveCoreInfo);

    void setMultiRtcInfo(IMultiRtcInfoBridge iMultiRtcInfoBridge);

    void setPreRtcInfo(IPreRtcInfo iPreRtcInfo);

    void setSignExtra(String str);

    void setVendor(int i);

    void setVersionInfo(IUserVersionInfo iUserVersionInfo);

    void setWaitSec(long j);
}
