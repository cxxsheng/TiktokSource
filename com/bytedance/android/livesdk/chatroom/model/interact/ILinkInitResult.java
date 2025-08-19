package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2566809ux;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface ILinkInitResult extends FlexModel<ILinkInitResult> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAccessToken();

    String getAppId();

    String getAppSign();

    C2566809ux getChorusCDNInfo();

    ClientUIInfo getClientUIInfo();

    String getFunctionType2();

    int getLinkMicId();

    String getLinkMicIdStr();

    String getLinkerSessionId();

    String getLiveCoreExtInfo();

    IMultiLiveCoreInfoBridge getMultiLiveCoreInfo();

    IMultiRtcInfoBridge getMultiRtcInfo();

    List<Integer> getPlayModes();

    long getRivalLinkmicId();

    String getRivalLinkmicIdStr();

    String getRtcExtInfo();

    int getScene();

    String getSubRoomToken();

    int getUiLayout();

    int getVendor();

    boolean isFirstInit();

    boolean isFlexibleTeamFight();

    boolean isSupportVideo();

    boolean isTeamFightShowing();

    void setAccessToken(String str);

    void setAppId(String str);

    void setAppSign(String str);

    void setChorusCDNInfo(C2566809ux c2566809ux);

    void setFirstInit(boolean z);

    void setFlexibleTeamFight(boolean z);

    void setFunctionType2(String str);

    void setLinkMicId(int i);

    void setLinkMicIdStr(String str);

    void setLiveCoreExtInfo(String str);

    void setMultiLiveCoreInfo(IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge);

    void setMultiRtcInfo(IMultiRtcInfoBridge iMultiRtcInfoBridge);

    void setPlayModes(List<Integer> list);

    void setRivalLinkmicId(long j);

    void setRivalLinkmicIdStr(String str);

    void setRtcExtInfo(String str);

    void setScene(int i);

    void setSubRtcExtInfo(String str);

    void setSupportVideo(boolean z);

    void setTeamFightShowing(boolean z);

    void setUiLayout(int i);

    void setVendor(int i);
}
