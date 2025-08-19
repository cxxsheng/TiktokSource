package com.bytedance.android.live.revlink.api;

import X.AnonymousClass0610;
import X.C0BUY;
import X.C0QHP;
import X.C175I;
import X.C17CX;
import X.C17M1;
import X.C21041117Fm;
import X.C21041517Fq;
import X.C316830CNi;
import X.InterfaceC1430640nDv;
import X.InterfaceC1460850o0e;
import X.InterfaceC1588160rJz;
import X.InterfaceC1607106Aw;
import X.InterfaceC1610706Cg;
import X.InterfaceC1641120shP;
import X.InterfaceC1647280srL;
import X.InterfaceC1663606Wp;
import X.InterfaceC20862716di;
import X.InterfaceC20865516eA;
import X.InterfaceC20897416jJ;
import X.InterfaceC20899716jg;
import X.InterfaceC20920216mz;
import X.InterfaceC20989816yD;
import X.InterfaceC21036817Dv;
import X.InterfaceC21047317Hw;
import X.InterfaceC21057717Lw;
import X.InterfaceC21058917Mi;
import X.InterfaceC903290ZOy;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.revlink.impl.RevLinkService")
/* loaded from: classes39.dex */
public interface ILinkService extends InterfaceC21047317Hw, InterfaceC20897416jJ, InterfaceC1610706Cg {
    @Override // X.InterfaceC20897416jJ
    /* synthetic */ AnonymousClass0610 createRevMultiControlWidget(InterfaceC20865516eA interfaceC20865516eA, ViewGroup viewGroup, Boolean bool, boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ C316830CNi createRevRtcData();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ LivePlayScope enterLivePlay(C21041117Fm c21041117Fm);

    @Override // X.InterfaceC20897416jJ
    /* synthetic */ Class<? extends Widget> getAnchorTicketWidgetClass();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC20920216mz getConnectService();

    /* synthetic */ String getConnectionType();

    /* synthetic */ int getCurrentAudienceCount();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ int getEnterRoomLinkmicScene();

    @Override // X.InterfaceC20897416jJ
    /* synthetic */ C17M1 getInteractFeedView(Context context, C17CX c17cx, int i, InterfaceC21036817Dv interfaceC21036817Dv);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ List<InterfaceC21057717Lw> getInteractFeedViewImCaches();

    /* synthetic */ String getInviteModeStatus();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ String getLinkAnchorCount();

    /* synthetic */ C0QHP getLinkRegionService();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC1641120shP getLinkRegionServiceExternal();

    InterfaceC20989816yD getLiveCore();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC903290ZOy getMultiAnchorService();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ C175I getMultiAnchorService();

    IMultiAnchorEvent getMultiAnchorStatus();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC1430640nDv getPanelServiceExternal();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ C0BUY getPerfManager();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC20899716jg getPerfManager();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC1663606Wp getPkService();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC1647280srL getPkService();

    @Override // X.InterfaceC20897416jJ
    /* synthetic */ Class<? extends Widget> getProfitInteractionWidgetClass();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC1607106Aw getRevLinkAudioDetectExternal();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ long getRevLinkControlLoadTs();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC21058917Mi getRevLinkControlService();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC1460850o0e getRevenueLinkDataHolder();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC1588160rJz getRevenueLinkDataHolder();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ InterfaceC20862716di getRtcService();

    /* synthetic */ Map<String, String> getUidToStreamRegionKeyMap();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ boolean isSpatialAudioEnable(int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void leaveLivePlay(LivePlayScope livePlayScope);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void markAddPkBackground(LivePlayScope livePlayScope, boolean z);

    @Override // X.InterfaceC20897416jJ
    /* synthetic */ void notifyAudienceEngineEvent();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyAudienceSelfJoin(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyAudienceSelfLeave();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyCleanModeChanged(int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyIsCleanModeChanged(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyPauseStatus(int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyPkAnchorSilenceStatus(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyPkAudienceUnload();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyPkRenderWidth(int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyRenderSizeChanged(int i, int i2);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyRtcData(String str);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyStartAudioDiagnosis();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyStopLive(int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void notifyUserClose();

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void onAudienceJoinGuestLink(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void onAudienceJoinSelfLink(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void onMultiAnchorStateChange(int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void receiveChorusMessage(IChorusMessageBridge iChorusMessageBridge);

    void registerPkStateChangeObserver(Observer<C21041517Fq> observer);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void setEnterRoomTime(long j);

    void setFeatureParams(JSONObject jSONObject);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void setSkipRoomStatsSync(boolean z);

    void unRegisterPkStateChangeObserver(Observer<C21041517Fq> observer);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateAudienceMemberCount(long j);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateEnterParams(LivePlayScope livePlayScope, long j);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateEnterRoomViewMock(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateFeedParams(LivePlayScope livePlayScope, int i, int i2, int i3, long j);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateFirstFrameSei(String str);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateInteractAnchorParam(String str);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateInteractLayoutShow(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateInteractMarginTop(LivePlayScope livePlayScope, int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateKeyboardStatus(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateLiveMode(LiveMode liveMode);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateLoad0Ts(long j);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateLoad1Ts(long j);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateMicRoomAnchorStatus(int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updatePkLeftMargin(LivePlayScope livePlayScope, int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updatePkMovedMarginTop(LivePlayScope livePlayScope, int i);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updatePortrait(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updatePushStreamInfo(double d, double d2, double d3);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateStableMode(boolean z);

    @Override // X.InterfaceC21047317Hw
    /* synthetic */ void updateVideoHeight(LivePlayScope livePlayScope, int i, int i2);
}
