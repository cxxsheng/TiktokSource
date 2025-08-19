package com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter;

import X.AbstractC1443570nYm;
import X.C04YG;
import X.C061G;
import X.C07NN;
import X.C0ZOY;
import X.C0ZPF;
import X.C0ZW8;
import X.C1486650ogG;
import X.C1580720r7z;
import X.C1585600rFr;
import X.C1587380rIj;
import X.C1592420rQr;
import X.C1593530rSe;
import X.C1593870rTC;
import X.C1593900rTF;
import X.C1598090ra0;
import X.C1674706aM;
import X.C1685206c3;
import X.C1756906nc;
import X.C1875807Gf;
import X.C270180Abd;
import X.C312290C5w;
import X.C668970Q5s;
import X.C672110QHu;
import X.C903280ZOx;
import X.C903450ZPo;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1424960n4l;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1587330rIe;
import X.InterfaceC1593440rSV;
import X.InterfaceC1593890rTE;
import X.InterfaceC1593920rTH;
import X.InterfaceC1599400rc7;
import X.InterfaceC1702406ep;
import X.InterfaceC1754706nG;
import X.InterfaceC308780Bwn;
import X.InterfaceC312270C5u;
import X.InterfaceC314510CEk;
import X.InterfaceC903120ZOh;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS160S0100000_22;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.EqualTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveBottomRightCardShowEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarMiniAppState;
import com.bytedance.android.livesdk.config.LIVE_PUBLIC_SCREEN_OPTIMIZE_CLEAR_POS;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.model.PaidShowShareTicketInfo;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S0010000_32;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveRoomEnvStateHolder implements InterfaceC1593890rTE, Observer<KVData>, InterfaceC1587330rIe {
    public String A;
    public final List<Disposable> B;
    public int C;
    public final AObjectS160S0100000_22 D;
    public final AObjectS160S0100000_22 E;
    public final DataCenter a;
    public final RoomContext b;
    public final InterfaceC1593440rSV c;
    public final boolean d;
    public int e;
    public boolean f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6613m;
    public C0ZPF n;
    public C903280ZOx o;
    public boolean p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6614t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public final boolean LJIIJJI() {
        return DataCenterExtensionsKt.isAnchor(this.a, false);
    }

    public final boolean LJIJJLI() {
        return this.c.isBannerContainerVisible();
    }

    @Override // X.InterfaceC1593890rTE
    public final boolean LLFZ() {
        return this.b.LLFZ();
    }

    public final int LJI() {
        C903280ZOx c903280ZOx = this.o;
        if (c903280ZOx != null) {
            return c903280ZOx.LIZJ;
        }
        return 0;
    }

    public final int LJIIIZ() {
        C0ZPF c0zpf = this.n;
        if (c0zpf != null) {
            return c0zpf.LIZJ;
        }
        return 0;
    }

    public final boolean LJJIJ() {
        C903280ZOx c903280ZOx = this.o;
        if (c903280ZOx == null || !c903280ZOx.LIZ || !c903280ZOx.LIZIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJLIJ() {
        return DataCenterExtensionsKt.room(this.a).isMediaRoom();
    }

    public final boolean LJJIL() {
        int i = this.s;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public final boolean LJJJJIZL() {
        return C07NN.LIZLLL(this.a).sg();
    }

    public final boolean LJJJJLL() {
        C0ZPF c0zpf = this.n;
        if (c0zpf == null || !c0zpf.LIZ || !c0zpf.LIZIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJJJLL() {
        if (DataCenterExtensionsKt.getLiveMode(this.a) == LiveMode.VIDEO) {
            return true;
        }
        return false;
    }

    public final boolean LJJL() {
        return DataCenterExtensionsKt.room(this.a).isWithLinkMic();
    }

    public final int LIZJ() {
        EqualTalkRoomEvent equalTalkRoomEvent = (EqualTalkRoomEvent) this.a.get("cmd_equal_talkroom_state_change", (String) new EqualTalkRoomEvent(1));
        if (equalTalkRoomEvent == null || equalTalkRoomEvent.what != 0 || equalTalkRoomEvent.bottom <= 0) {
            return 0;
        }
        return equalTalkRoomEvent.bottom;
    }

    public final int LJ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtV50;
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (interfaceC1162204ZtV50 = interfaceC1593920rTHLIZ.v50()) != null) {
            return interfaceC1162204ZtV50.getValue().intValue();
        }
        return 0;
    }

    public final int LJFF() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            return interfaceC314510CEkDynamicService.N0();
        }
        return 0;
    }

    public final int LJII() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            return iInteractService.getCurrentScene();
        }
        return 0;
    }

    public final int LJIIIIZZ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtQm;
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ != null && (interfaceC1162204ZtQm = interfaceC1593920rTHLIZ.Qm()) != null) {
            return interfaceC1162204ZtQm.getValue().intValue();
        }
        return 0;
    }

    public final boolean LJIIJ() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || iInteractService.getCurUILayout() != 30) {
            return false;
        }
        return true;
    }

    public final boolean LJIIL() {
        return this.b.bl1().getValue().booleanValue();
    }

    public final boolean LJIILIIL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtO60;
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ == null || (interfaceC1162204ZtO60 = interfaceC1593920rTHLIZ.o60()) == null || !interfaceC1162204ZtO60.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean LJIILLIIL() {
        Object obj = this.a.get("data_live_app_widget_guide_show", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    public final boolean LJIJ() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || iInteractService.getCurUILayout() != 28) {
            return false;
        }
        return true;
    }

    public final boolean LJIJI() {
        if (this.a.get("data_live_mode", (String) LiveMode.VIDEO) == LiveMode.AUDIO) {
            return true;
        }
        return false;
    }

    public final boolean LJIL() {
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            Object obj = null;
            Object obj2 = dataCenter.get("data_feedback_bottom_right_card_show", (String) null);
            if (obj2 instanceof Boolean) {
                obj = obj2;
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }

    public final boolean LJJIFFI() {
        Boolean bool = (Boolean) this.a.get("data_common_casting_show");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean LJJIII() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || iInteractService.getCurUILayout() != 16) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIZI() {
        Room room = DataCenterExtensionsKt.room(this.a);
        RoomContext roomContext = this.b;
        if (room == null || roomContext == null) {
            return false;
        }
        LiveMode streamType = room.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        if (streamType != LiveMode.SCREEN_RECORD && streamType != LiveMode.THIRD_PARTY) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJIIJIL() {
        Object obj = null;
        Object obj2 = this.a.get("data_is_score_open", (String) null);
        if (obj2 instanceof Boolean) {
            obj = obj2;
        }
        return Intrinsics.areEqual(obj, Boolean.TRUE);
    }

    public final boolean LJJIJIL() {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = DataCenterExtensionsKt.room(this.a).sceneTypeInfo;
        if (roomSpecificSceneTypeInfo == null || roomSpecificSceneTypeInfo.isLandscapeVerticalRoom() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJJJ() {
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        if (interfaceC1754706nGLJIILJJIL != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            if (MultiTabManagerImpl.LIZ.LJI(this.a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJJJ() {
        if (this.b.jm1().getValue().booleanValue() && this.d) {
            return true;
        }
        return false;
    }

    public final boolean LJJJJI() {
        if (!((PaidShowShareTicketInfo) this.a.get("paid_live_show_share_ticket_panel", (String) new PaidShowShareTicketInfo("", false))).getShow()) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJa0;
        InterfaceC1593920rTH interfaceC1593920rTHLIZ = C1580720r7z.LIZ();
        if (interfaceC1593920rTHLIZ == null || (interfaceC1162204ZtJa0 = interfaceC1593920rTHLIZ.ja0()) == null || !interfaceC1162204ZtJa0.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJZ() {
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC308780BwnTeamFightService = iInteractService.teamFightService()) != null) {
            return interfaceC308780BwnTeamFightService.isTeamFightShowing();
        }
        return false;
    }

    public final boolean LJJJJZI() {
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        if (interfaceC1754706nGLJIILJJIL != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            if (MultiTabManagerImpl.LIZ.LJI(this.a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJJLIIL() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || !iInteractService.isVideoChorus()) {
            return false;
        }
        return true;
    }

    public final int LJJLI() {
        C1587380rIj c1587380rIj = C1587380rIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get ktv right margin : ");
        sb.append(this.e);
        c1587380rIj.LIZJ(StringBuilderCache.release(sb));
        return this.e;
    }

    public final int LJJLIIIJILLIZJL() {
        Object obj = this.a.get("data_common_talk_room_match_screen", (String) (-1));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    public final boolean LJJ() {
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU00;
        InterfaceC1599400rc7 value;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.a, this.b);
        if (interfaceC1583400rCJLIZ == null || (interfaceC1702406epU00 = interfaceC1583400rCJLIZ.U00()) == null || (value = interfaceC1702406epU00.getValue()) == null || !value.jZ0().getValue().booleanValue() || !value.xH().getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIJ() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getCurUILayout() == 16) {
            return true;
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && iInteractService2.getCurUILayout() == 15) {
            return true;
        }
        return false;
    }

    public final boolean LJJIIZ() {
        IInteractService iInteractService;
        EqualTalkRoomEvent equalTalkRoomEvent = (EqualTalkRoomEvent) this.a.get("cmd_equal_talkroom_state_change", (String) new EqualTalkRoomEvent(1));
        if (equalTalkRoomEvent != null && equalTalkRoomEvent.what == 0) {
            return true;
        }
        if (C1593900rTF.LIZ.getValue().booleanValue() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService.currentUILayoutNeedAdjustCommentHeight()) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIIJI() {
        try {
            if (((Integer) this.a.get("data_link_state", (String) 0)).intValue() <= 2) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.adj.lay3.ada.liv273", "isinint4mod1", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LJJJLZIJ() {
        Object obj = this.a.get("data_link_state", (String) null);
        if (!(obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null && C270180Abd.LIZ(num.intValue(), 32)) {
            return true;
        }
        return false;
    }

    public final int LJJLIIIIJ() {
        Integer numValueOf;
        Object obj = this.a.get("data_bottom_right_state", (String) null);
        if (!(obj instanceof ToolbarMiniAppState)) {
            obj = null;
        }
        ToolbarMiniAppState toolbarMiniAppState = (ToolbarMiniAppState) obj;
        if (toolbarMiniAppState == null || !toolbarMiniAppState.isShow() || toolbarMiniAppState.getWidth() <= 0 || (numValueOf = Integer.valueOf(toolbarMiniAppState.getWidth())) == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    public final boolean LJJJJLI() {
        int iIntValue = 0;
        try {
            Object obj = this.a.get("data_link_state", (String) 0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            iIntValue = ((Number) obj).intValue();
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlServiceExternal().LJLILLLLZI()) {
                if (new SSettingKey<Boolean>() { // from class: X.0OnD
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    iIntValue = 4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.adj.lay3.ada.liv273", "ispk", "java/lang/Exception", ProfileManager.VERSION);
        }
        return C270180Abd.LIZ(iIntValue, 4);
    }

    public final boolean LJJJZ() {
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        RoomContext roomContextLIZLLL2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn12;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        InterfaceC1162204Zt<Room> room;
        Room value3;
        IRoomBasisData basisRoomData = DataCenterExtensionsKt.room(this.a).getBasisRoomData();
        if (basisRoomData == null) {
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (room = roomContextLIZLLL3.getRoom()) != null && (value3 = room.getValue()) != null) {
                basisRoomData = value3.getBasisRoomData();
            } else {
                basisRoomData = null;
            }
        }
        if ((basisRoomData == null || !Intrinsics.areEqual(basisRoomData.isCustomizeAudioRoom(), Boolean.TRUE) || (roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (interfaceC1702406epIn12 = roomContextLIZLLL2.in1()) == null || (value2 = interfaceC1702406epIn12.getValue()) == null || (c312290C5wLJJIII2 = value2.LJJIII()) == null || c312290C5wLJJIII2.LIZIZ != 25) && ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (interfaceC1702406epIn1 = roomContextLIZLLL.in1()) == null || (value = interfaceC1702406epIn1.getValue()) == null || (c312290C5wLJJIII = value.LJJIII()) == null || c312290C5wLJJIII.LIZIZ != 29)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1587330rIe
    public final void unloadModel() {
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        C903450ZPo c903450ZPoLIZLLL;
        C0ZOY c0zoyGameExtraRenderController;
        C1685206c3 c1685206c3LIZLLL;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        Iterator it = ((ArrayList) this.B).iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null) {
            eventHubLIZLLL.LIZ().removeObserver(this.D);
            eventHubLIZLLL.getExtraViewBottom().removeObserver(this.E);
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (c0zoyGameExtraRenderController = currentClient2.gameExtraRenderController()) != null && (c1685206c3LIZLLL = c0zoyGameExtraRenderController.LIZLLL()) != null) {
            c1685206c3LIZLLL.LIZ.removeObserver(this.D);
            c1685206c3LIZLLL.LIZIZ.removeObserver(this.E);
        }
        ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient3 != null && (interfaceC903120ZOhMultiRenderController = currentClient3.multiRenderController()) != null && (c903450ZPoLIZLLL = interfaceC903120ZOhMultiRenderController.LIZLLL()) != null) {
            c903450ZPoLIZLLL.LIZ.removeObserver(this.D);
            c903450ZPoLIZLLL.LIZIZ.removeObserver(this.E);
        }
        ((ArrayList) this.B).clear();
    }

    public final void LJJLIIIJ(int i) {
        this.a.lambda$put$1("data_voice_chat_public_screen_height", Integer.valueOf(i));
    }

    @Override // X.InterfaceC1587330rIe
    public final void LJJJJJ(DataCenter dataCenter) {
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        C903450ZPo c903450ZPoLIZLLL;
        C0ZOY c0zoyGameExtraRenderController;
        C1685206c3 c1685206c3LIZLLL;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyKtvCardState = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).ktvCardState();
        if (interfaceC1162704ZyKtvCardState != null) {
            Integer value = interfaceC1162704ZyKtvCardState.getValue();
            if (value != null && value.intValue() > 0) {
                this.e = value.intValue();
            }
            Observable<AbstractC1443570nYm<Integer>> observableOnValueChanged = interfaceC1162704ZyKtvCardState.onValueChanged();
            if (observableOnValueChanged != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS906S0100000_22(this, 237), 327))) != null) {
                ((ArrayList) this.B).add(disposableSubscribe);
            }
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null) {
            eventHubLIZLLL.LIZ().observeForever(this.D);
            eventHubLIZLLL.getExtraViewBottom().observeForever(this.E);
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (c0zoyGameExtraRenderController = currentClient2.gameExtraRenderController()) != null && (c1685206c3LIZLLL = c0zoyGameExtraRenderController.LIZLLL()) != null) {
            c1685206c3LIZLLL.LIZ.observeForever(this.D);
            c1685206c3LIZLLL.LIZIZ.observeForever(this.E);
        }
        ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient3 != null && (interfaceC903120ZOhMultiRenderController = currentClient3.multiRenderController()) != null && (c903450ZPoLIZLLL = interfaceC903120ZOhMultiRenderController.LIZLLL()) != null) {
            c903450ZPoLIZLLL.LIZ.observeForever(this.D);
            c903450ZPoLIZLLL.LIZIZ.observeForever(this.E);
        }
        C0ZW8 c0zw8 = (C0ZW8) C1486650ogG.LIZLLL(C0ZW8.class);
        if (c0zw8 != null) {
            Long l = (Long) dataCenter.get("data_room_id", (String) 0L);
            Intrinsics.checkNotNull(l);
            ((ArrayList) this.B).add(c0zw8.LLIZ(l.longValue()).doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 717), 327)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS906S0100000_22(dataCenter, 235), 327)));
        }
        InterfaceC1424960n4l interfaceC1424960n4l = (InterfaceC1424960n4l) C1486650ogG.LIZLLL(InterfaceC1424960n4l.class);
        if (interfaceC1424960n4l != null) {
            ((ArrayList) this.B).add(interfaceC1424960n4l.m1().doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 718), 327)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS906S0100000_22(dataCenter, 236), 327)));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtMl1;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtCl1;
        boolean z;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtFl12;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtKl1;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            Object obj2 = null;
            switch (key.hashCode()) {
                case -1595752242:
                    if (key.equals("data_paid_live_ticket_card_show")) {
                        Object data = kVData.getData();
                        if (data instanceof Boolean) {
                            obj2 = data;
                        }
                        Boolean bool = (Boolean) obj2;
                        if (bool != null) {
                            this.i = bool.booleanValue();
                            break;
                        }
                    }
                    break;
                case -1540323875:
                    if (key.equals("cmd_pk_state_change")) {
                        Object data2 = kVData.getData();
                        if (!(data2 instanceof LinkCrossRoomEvent)) {
                            data2 = null;
                        }
                        LinkCrossRoomEvent linkCrossRoomEvent = (LinkCrossRoomEvent) data2;
                        if (linkCrossRoomEvent != null) {
                            int i = linkCrossRoomEvent.LIZ;
                            if (i == 0) {
                                this.u = true;
                                this.v = linkCrossRoomEvent.streamBottom;
                                this.w = linkCrossRoomEvent.referMultiAnchor;
                                break;
                            } else if (i == 1) {
                                Object obj3 = linkCrossRoomEvent.LIZIZ;
                                if (obj3 instanceof Boolean) {
                                    obj2 = obj3;
                                }
                                if (!Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                                    this.u = false;
                                    this.v = 0;
                                    this.w = false;
                                    C1593530rSe.A.getClass();
                                    C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                                    if (c1593530rSeLIZ != null && (interfaceC1162204ZtKl1 = c1593530rSeLIZ.kl1()) != null) {
                                        interfaceC1162204ZtKl1.setValue(new C1598090ra0(-10086, 1));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case -1518101862:
                    if (key.equals("data_live_interactive_component_show")) {
                        Object data3 = kVData.getData();
                        if (data3 instanceof Boolean) {
                            obj2 = data3;
                        }
                        Boolean bool2 = (Boolean) obj2;
                        if (bool2 != null) {
                            this.j = bool2.booleanValue();
                            break;
                        }
                    }
                    break;
                case -1381247050:
                    if (key.equals("data_promotion_right_card_container_show")) {
                        Object data4 = kVData.getData();
                        if (!(data4 instanceof Boolean)) {
                            data4 = null;
                        }
                        Boolean bool3 = (Boolean) data4;
                        if (bool3 != null) {
                            boolean zBooleanValue = bool3.booleanValue();
                            this.h = zBooleanValue;
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL != null) {
                                C1585600rFr.LIZ(new ALambdaS39S0010000_32(zBooleanValue, 1), roomContextLIZLLL);
                                break;
                            }
                        }
                    }
                    break;
                case -1130046128:
                    if (key.equals("cmd_interact_player_view_change")) {
                        Object data5 = kVData.getData();
                        if (data5 instanceof LiveInRoomVideoChangeEvent) {
                            obj2 = data5;
                        }
                        LiveInRoomVideoChangeEvent liveInRoomVideoChangeEvent = (LiveInRoomVideoChangeEvent) obj2;
                        if (liveInRoomVideoChangeEvent != null) {
                            this.f = liveInRoomVideoChangeEvent.isOn();
                            this.g = liveInRoomVideoChangeEvent.getWidth();
                            break;
                        }
                    }
                    break;
                case -1091008631:
                    if (key.equals("cmd_multi_state_change")) {
                        Object data6 = kVData.getData();
                        if (data6 instanceof C672110QHu) {
                            obj2 = data6;
                        }
                        C672110QHu c672110QHu = (C672110QHu) obj2;
                        if (c672110QHu != null) {
                            int i2 = c672110QHu.LJ;
                            if (i2 == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.p = z;
                            this.q = c672110QHu.LJFF;
                            this.r = c672110QHu.LJII;
                            this.s = c672110QHu.LJIIL;
                            this.f6614t = c672110QHu.LJIILIIL;
                            if (i2 == 2 && LIVE_PUBLIC_SCREEN_OPTIMIZE_CLEAR_POS.INSTANCE.getValue().booleanValue()) {
                                C1593530rSe.A.getClass();
                                C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                                if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtFl12 = c1593530rSeLIZ2.fl1()) != null) {
                                    interfaceC1162204ZtFl12.setValue(new C1598090ra0(-10086, 1));
                                }
                            }
                            this.u = false;
                            break;
                        }
                    }
                    break;
                case -547104593:
                    if (key.equals("cmd_ugc_linked_room_state_change")) {
                        Object data7 = kVData.getData();
                        if (data7 instanceof C1875807Gf) {
                            obj2 = data7;
                        }
                        C1875807Gf c1875807Gf = (C1875807Gf) obj2;
                        if (c1875807Gf != null) {
                            this.x = c1875807Gf.LIZ;
                            this.y = c1875807Gf.LIZIZ;
                            break;
                        }
                    }
                    break;
                case -96741143:
                    if (key.equals("cmd_multi_room_pk_state_change")) {
                        Object data8 = kVData.getData();
                        if (data8 instanceof Boolean) {
                            obj2 = data8;
                        }
                        Boolean bool4 = (Boolean) obj2;
                        if (bool4 != null) {
                            bool4.booleanValue();
                            break;
                        }
                    }
                    break;
                case 694542470:
                    if (key.equals("cmd_equal_talkroom_state_change")) {
                        Object data9 = kVData.getData();
                        if (data9 instanceof EqualTalkRoomEvent) {
                            obj2 = data9;
                        }
                        EqualTalkRoomEvent equalTalkRoomEvent = (EqualTalkRoomEvent) obj2;
                        if (equalTalkRoomEvent != null && equalTalkRoomEvent.what == 1 && LIVE_PUBLIC_SCREEN_OPTIMIZE_CLEAR_POS.INSTANCE.getValue().booleanValue()) {
                            C1593530rSe.A.getClass();
                            C1593530rSe c1593530rSeLIZ3 = C061G.LIZ();
                            if (c1593530rSeLIZ3 != null && (interfaceC1162204ZtCl1 = c1593530rSeLIZ3.cl1()) != null) {
                                interfaceC1162204ZtCl1.setValue(new C1598090ra0(-10086, 1));
                                break;
                            }
                        }
                    }
                    break;
                case 760150158:
                    if (key.equals("cmd_video_chorus_state_change")) {
                        Object data10 = kVData.getData();
                        if (data10 instanceof Boolean) {
                            obj2 = data10;
                        }
                        Boolean bool5 = (Boolean) obj2;
                        if (bool5 != null && !bool5.booleanValue() && C1593870rTC.LIZ.getValue().booleanValue()) {
                            C1593530rSe.A.getClass();
                            C1593530rSe c1593530rSeLIZ4 = C061G.LIZ();
                            if (c1593530rSeLIZ4 != null && (interfaceC1162204ZtMl1 = c1593530rSeLIZ4.ml1()) != null) {
                                interfaceC1162204ZtMl1.setValue(new C1598090ra0(-10086, 1));
                                break;
                            }
                        }
                    }
                    break;
                case 938990556:
                    if (key.equals("cmd_live_request_text_message_height_change")) {
                        Object data11 = kVData.getData();
                        if (data11 instanceof Integer) {
                            obj2 = data11;
                        }
                        Integer num = (Integer) obj2;
                        if (num != null) {
                            this.C = num.intValue();
                            break;
                        }
                    }
                    break;
                case 1390578228:
                    if (key.equals("cmd_link_multi_to_pk_event")) {
                        this.p = false;
                        C1593530rSe.A.getClass();
                        C1593530rSe c1593530rSeLIZ5 = C061G.LIZ();
                        if (c1593530rSeLIZ5 != null && (interfaceC1162204ZtFl1 = c1593530rSeLIZ5.fl1()) != null) {
                            interfaceC1162204ZtFl1.setValue(new C1598090ra0(-10086, 1));
                            break;
                        }
                    }
                    break;
                case 2035962867:
                    if (key.equals("data_live_bottom_right_card_show")) {
                        Object data12 = kVData.getData();
                        if (data12 instanceof LiveBottomRightCardShowEvent) {
                            obj2 = data12;
                        }
                        LiveBottomRightCardShowEvent liveBottomRightCardShowEvent = (LiveBottomRightCardShowEvent) obj2;
                        if (liveBottomRightCardShowEvent != null) {
                            this.l = liveBottomRightCardShowEvent.isShowing();
                            this.f6613m = liveBottomRightCardShowEvent.getWidth();
                            break;
                        }
                    }
                    break;
                case 2147375792:
                    if (key.equals("data_live_welfare_component_show")) {
                        Object data13 = kVData.getData();
                        if (data13 instanceof Boolean) {
                            obj2 = data13;
                        }
                        Boolean bool6 = (Boolean) obj2;
                        if (bool6 != null) {
                            this.k = bool6.booleanValue();
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public LiveRoomEnvStateHolder(DataCenter dataCenter, RoomContext roomDataContext, InterfaceC1593440rSV pageUIAdapter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomDataContext, "roomDataContext");
        Intrinsics.checkNotNullParameter(pageUIAdapter, "pageUIAdapter");
        this.a = dataCenter;
        this.b = roomDataContext;
        this.c = pageUIAdapter;
        this.d = C668970Q5s.LJJIZ();
        this.A = "default";
        this.B = new ArrayList();
        this.C = -10086;
        this.D = new AObjectS160S0100000_22(this, 111);
        this.E = new AObjectS160S0100000_22(this, 110);
        dataCenter.observe("cmd_interact_player_view_change", this, true);
        dataCenter.observe("data_promotion_right_card_container_show", this, true);
        dataCenter.observe("cmd_live_request_text_message_height_change", this, true);
        dataCenter.observe("data_paid_live_ticket_card_show", this, true);
        dataCenter.observe("cmd_multi_room_pk_state_change", this, true);
        dataCenter.observe("cmd_link_multi_to_pk_event", this, true);
        dataCenter.observe("cmd_pk_state_change", this, true);
        dataCenter.observe("data_live_welfare_component_show", this, true);
        dataCenter.observe("data_live_bottom_right_card_show", this, true);
        dataCenter.observe("cmd_ugc_linked_room_state_change", this, true);
        dataCenter.observeForever("data_live_interactive_component_show", this, true);
        dataCenter.observeForever("cmd_multi_state_change", this, true);
        dataCenter.observeForever("cmd_equal_talkroom_state_change", this);
        Boolean bool = Boolean.FALSE;
        Object obj = dataCenter.get("data_live_interactive_component_show", (String) bool);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.j = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_live_welfare_component_show", (String) bool);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.k = ((Boolean) obj2).booleanValue();
        this.l = ((LiveBottomRightCardShowEvent) dataCenter.get("data_live_bottom_right_card_show", (String) new LiveBottomRightCardShowEvent(false, 0))).isShowing();
        this.f6613m = ((LiveBottomRightCardShowEvent) dataCenter.get("data_live_bottom_right_card_show", (String) new LiveBottomRightCardShowEvent(false, 0))).getWidth();
        Object value = PublicScreenABHelper.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((C1592420rQr) value).LIZ() && !FoldScreenUtils.LJFF()) {
            roomDataContext.Cl1().LIZ(new ALambdaS916S0100000_32(this, 716));
        }
    }
}
