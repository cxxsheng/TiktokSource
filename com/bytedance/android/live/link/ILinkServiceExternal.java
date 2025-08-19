package com.bytedance.android.live.link;

import X.AnonymousClass0610;
import X.C0BUY;
import X.C0CMU;
import X.C0CPA;
import X.C17GE;
import X.C316830CNi;
import X.InterfaceC1430640nDv;
import X.InterfaceC1460840o0d;
import X.InterfaceC1607106Aw;
import X.InterfaceC1641120shP;
import X.InterfaceC20865516eA;
import X.InterfaceC20920216mz;
import X.InterfaceC316780CNd;
import X.InterfaceC908010Zcy;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.IFeedRevenueContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import java.util.List;
import kotlin.Deprecated;

@ServiceLookup("com.bytedance.android.live.revenue.service.link.LinkServiceWrapper")
/* loaded from: classes25.dex */
public interface ILinkServiceExternal extends IService {
    AnonymousClass0610 createRevMultiControlWidget(InterfaceC20865516eA interfaceC20865516eA, ViewGroup viewGroup, Boolean bool, boolean z);

    C316830CNi createRevRtcData();

    int currentRoomLayoutType();

    LivePlayScope enterLivePlay(DataCenter dataCenter);

    String getAnchorCount();

    Class<? extends Widget> getAnchorLinkWidget();

    @Deprecated(message = "ticketWidgetClass")
    Class<? extends Widget> getAnchorTicketWidgetClass();

    InterfaceC1607106Aw getAudioDetectService();

    InterfaceC20920216mz getConnectService();

    InterfaceC1460840o0d getControlService();

    @Deprecated(message = "controlService")
    InterfaceC1460840o0d getControlServiceExternal();

    int getEnterRoomLinkmicScene();

    IInteractFeedView getInteractFeedView(Context context, SeiAppData seiAppData, int i, IFeedRevenueContext iFeedRevenueContext);

    List<InterfaceC908010Zcy> getInteractFeedViewImCaches();

    @Deprecated(message = "linkAnchorCount")
    String getLinkAnchorCount();

    C17GE getMultiAnchorService();

    @Deprecated(message = "multiAnchorService")
    C17GE getMultiAnchorServiceExternal();

    InterfaceC316780CNd getMultiDataHolder();

    @Deprecated(message = "multiDataHolder")
    InterfaceC316780CNd getMultiDataHolderExternal();

    InterfaceC1430640nDv getPanelService();

    @Deprecated(message = "panelService")
    InterfaceC1430640nDv getPanelServiceExternal();

    C0BUY getPerfManager();

    @Deprecated(message = "perfManager")
    C0BUY getPerfManagerExternal();

    C0CMU getPkService();

    @Deprecated(message = "pkService")
    C0CMU getPkServiceExternal();

    @Deprecated(message = "profitWidgetClass")
    Class<? extends Widget> getProfitInteractionWidgetClass();

    Class<? extends Widget> getProfitWidgetClass();

    InterfaceC1641120shP getRegionService();

    long getRevLinkControlLoadTs();

    C0CPA getRtcService();

    Class<? extends Widget> getTicketWidgetClass();

    boolean isSpatialAudioEnable(int i);

    void leaveLivePlay(LivePlayScope livePlayScope);

    void loadAnchorLinkContextWidget(WidgetManager widgetManager);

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
