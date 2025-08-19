package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface ISwitchSceneResponse extends FlexModel<ISwitchSceneResponse> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ClientUIInfo getClientUiInfo();

    String getFunctionType2();

    List<IAnchorLinkUserBridge> getLinkedUsers();

    Map<Long, IRoomLinkerContentBridge> getLinkerContentMap();

    String getLiveCoreExtInfo();

    int getMaxMcNum();

    IMCUContent getMcuContent();

    IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    List<Integer> getPlayModes();

    String getRtcExtInfo();

    int getScene();

    long getTotalApply();

    long getTotalLinked();

    int getUiLayout();

    long getVersion();

    void setClientUiInfo(ClientUIInfo clientUIInfo);

    void setFunctionType2(String str);

    void setLinkUsers(List<IAnchorLinkUserBridge> list);

    void setLinkedUsers(List<IAnchorLinkUserBridge> list);

    void setLinkerContentMap(Map<Long, IRoomLinkerContentBridge> map);

    void setLiveCoreExtInfo(String str);

    void setMaxMcNum(int i);

    void setMcuContent(IMCUContent iMCUContent);

    void setMultiLiveCoreInfo(IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge);

    void setMultiRtcInfo(IMultiRtcInfoBridge iMultiRtcInfoBridge);

    void setPlayModes(List<Integer> list);

    void setRtcExtInfo(String str);

    void setScene(int i);

    void setTotalApply(long j);

    void setTotalLinked(long j);

    void setUiLayout(int i);

    void setVersion(long j);
}
