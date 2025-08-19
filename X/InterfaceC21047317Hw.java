package X;

import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.List;

/* renamed from: X.17Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21047317Hw {
    C316830CNi createRevRtcData();

    LivePlayScope enterLivePlay(C21041117Fm c21041117Fm);

    InterfaceC20920216mz getConnectService();

    int getEnterRoomLinkmicScene();

    List<InterfaceC21057717Lw> getInteractFeedViewImCaches();

    String getLinkAnchorCount();

    InterfaceC1641120shP getLinkRegionServiceExternal();

    InterfaceC903290ZOy getMultiAnchorService();

    InterfaceC1430640nDv getPanelServiceExternal();

    C0BUY getPerfManager();

    InterfaceC1663606Wp getPkService();

    InterfaceC1607106Aw getRevLinkAudioDetectExternal();

    long getRevLinkControlLoadTs();

    InterfaceC21058917Mi getRevLinkControlService();

    InterfaceC1588160rJz getRevenueLinkDataHolder();

    InterfaceC20862716di getRtcService();

    boolean isSpatialAudioEnable(int i);

    void leaveLivePlay(LivePlayScope livePlayScope);

    void markAddPkBackground(LivePlayScope livePlayScope, boolean z);

    void notifyAudienceSelfJoin(boolean z);

    void notifyAudienceSelfLeave();

    void notifyCleanModeChanged(int i);

    void notifyIsCleanModeChanged(boolean z);

    void notifyPauseStatus(int i);

    void notifyPkAnchorSilenceStatus(boolean z);

    void notifyPkAudienceUnload();

    void notifyPkRenderWidth(int i);

    void notifyRenderSizeChanged(int i, int i2);

    void notifyRtcData(String str);

    void notifyStartAudioDiagnosis();

    void notifyStopLive(int i);

    void notifyUserClose();

    void onAudienceJoinGuestLink(boolean z);

    void onAudienceJoinSelfLink(boolean z);

    void onMultiAnchorStateChange(int i);

    void receiveChorusMessage(IChorusMessageBridge iChorusMessageBridge);

    void setEnterRoomTime(long j);

    void setSkipRoomStatsSync(boolean z);

    void updateAudienceMemberCount(long j);

    void updateEnterParams(LivePlayScope livePlayScope, long j);

    void updateEnterRoomViewMock(boolean z);

    void updateFeedParams(LivePlayScope livePlayScope, int i, int i2, int i3, long j);

    void updateFirstFrameSei(String str);

    void updateInteractAnchorParam(String str);

    void updateInteractLayoutShow(boolean z);

    void updateInteractMarginTop(LivePlayScope livePlayScope, int i);

    void updateKeyboardStatus(boolean z);

    void updateLiveMode(LiveMode liveMode);

    void updateLoad0Ts(long j);

    void updateLoad1Ts(long j);

    void updateMicRoomAnchorStatus(int i);

    void updatePkLeftMargin(LivePlayScope livePlayScope, int i);

    void updatePkMovedMarginTop(LivePlayScope livePlayScope, int i);

    void updatePortrait(boolean z);

    void updatePushStreamInfo(double d, double d2, double d3);

    void updateStableMode(boolean z);

    void updateVideoHeight(LivePlayScope livePlayScope, int i, int i2);
}
