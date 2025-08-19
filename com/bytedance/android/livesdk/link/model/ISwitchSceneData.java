package com.bytedance.android.livesdk.link.model;

import X.C267490ATo;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ISwitchSceneData extends InterfaceC21248217yn<ISwitchSceneDataBridge>, ISwitchSceneDataBridge {
    public static final C267490ATo Companion = C267490ATo.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ISwitchSceneDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleAttachedInfoStr();

    int getDefaultUILayout();

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IAnchorLayoutInfo getLayoutInfo();

    List<IAnchorLinkUser> getLinkedUsers();

    String getLiveCoreExtInfo();

    IMultiChannelInfo getMultiChannelInfo();

    IMultiLiveCoreInfo getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    IPreRtcInfo getPreRtcInfo();

    String getRtcExtInfo();

    int getToScene();

    long getVersion();
}
