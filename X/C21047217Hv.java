package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.layer.api.ILiveRevLinkLayerService;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.service.base.RevenueExposedWrapperBase;
import com.bytedance.android.live.revenue.service.link.FeedRevenueContextImpl;
import com.bytedance.android.live.revenue.service.link.IInteractFeedViewImpl;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.BattleShellConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.link.LiveDynamicLayoutInit;
import com.bytedance.android.livesdkapi.service.IFeedRevenueContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21047217Hv extends RevenueExposedWrapperBase<ILinkService> implements ILinkServiceExternal {
    private final InterfaceC20897416jJ getReal() {
        return getRealInstance();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "ticketWidgetClass")
    public Class<? extends Widget> getAnchorTicketWidgetClass() {
        return getTicketWidgetClass();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "controlService")
    public InterfaceC1460840o0d getControlServiceExternal() {
        return getControlService();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "linkAnchorCount")
    public String getLinkAnchorCount() {
        return getAnchorCount();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "multiAnchorService")
    public C17GE getMultiAnchorServiceExternal() {
        return getMultiAnchorService();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "multiDataHolder")
    public InterfaceC316780CNd getMultiDataHolderExternal() {
        return getMultiDataHolder();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "panelService")
    public InterfaceC1430640nDv getPanelServiceExternal() {
        return getPanelService();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "perfManager")
    public C0BUY getPerfManagerExternal() {
        return getPerfManager();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "pkService")
    public C0CMU getPkServiceExternal() {
        return getPkService();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    @Deprecated(message = "profitWidgetClass")
    public Class<? extends Widget> getProfitInteractionWidgetClass() {
        return getProfitWidgetClass();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyAudienceSelfLeave() {
        getReal().notifyAudienceSelfLeave();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyPkAudienceUnload() {
        getReal().notifyPkAudienceUnload();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyStartAudioDiagnosis() {
        getReal().notifyStartAudioDiagnosis();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyUserClose() {
        getReal().notifyUserClose();
    }

    public C21047217Hv() {
        super(ILinkService.class);
        LiveDynamicLayoutInit.INSTANCE.initLiveDynamicLayout();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public C316830CNi createRevRtcData() {
        return getReal().createRevRtcData();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public int currentRoomLayoutType() {
        return getReal().getMultiAnchorService().currentRoomLayoutType();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public String getAnchorCount() {
        return getReal().getLinkAnchorCount();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public Class<? extends Widget> getAnchorLinkWidget() {
        return ((ILiveRevLinkLayerService) C1486650ogG.LIZJ(ILiveRevLinkLayerService.class)).getAnchorLinkWidget();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public InterfaceC1607106Aw getAudioDetectService() {
        return getReal().getRevLinkAudioDetectExternal();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public InterfaceC20920216mz getConnectService() {
        return getReal().getConnectService();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public InterfaceC1460840o0d getControlService() {
        final InterfaceC21058917Mi revLinkControlService = getReal().getRevLinkControlService();
        return new InterfaceC1460840o0d(revLinkControlService) { // from class: X.17Mh
            public final InterfaceC21058917Mi LIZ;

            @Override // X.InterfaceC1460840o0d
            public final String LIZIZ() {
                return this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC1460840o0d
            public final int LIZJ() {
                return this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1460840o0d
            public final Map<String, String> LIZLLL() {
                return this.LIZ.LIZLLL();
            }

            @Override // X.InterfaceC1460840o0d
            public final boolean LJ() {
                return this.LIZ.LJ();
            }

            @Override // X.InterfaceC1460840o0d
            public final void LJIILL() {
                this.LIZ.LJIILL();
            }

            @Override // X.InterfaceC1460840o0d
            public final boolean LJIIZILJ() {
                return this.LIZ.LJIIZILJ();
            }

            @Override // X.InterfaceC1460840o0d
            public final boolean LJIJ() {
                return this.LIZ.LJIJ();
            }

            @Override // X.InterfaceC1460840o0d
            public final boolean LJIJI() {
                return this.LIZ.LJIJI();
            }

            @Override // X.InterfaceC1460840o0d
            public final String LJJL() {
                return this.LIZ.LJJL();
            }

            @Override // X.InterfaceC1460840o0d
            public final boolean LJLILLLLZI() {
                return this.LIZ.LJLILLLLZI();
            }

            @Override // X.InterfaceC1460840o0d
            public final String getConnectionType() {
                return this.LIZ.getConnectionType();
            }

            @Override // X.InterfaceC1460840o0d
            public final int getMixStreamType() {
                return this.LIZ.getMixStreamType();
            }

            @Override // X.InterfaceC1460840o0d
            public final void LJFF(boolean z) {
                this.LIZ.LJFF(z);
            }

            @Override // X.InterfaceC1460840o0d
            public final void LJIIL(int i) {
                this.LIZ.LJIIL(i);
            }

            @Override // X.InterfaceC1460840o0d
            public final void unLoadOtherWidget(int i) {
                this.LIZ.unLoadOtherWidget(i);
            }

            {
                Intrinsics.checkNotNullParameter(revLinkControlService, "real");
                this.LIZ = revLinkControlService;
            }

            @Override // X.InterfaceC1460840o0d
            public final void LIZ(String event, HashMap<String, String> map) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.LIZ(event, map);
            }

            @Override // X.InterfaceC1460840o0d
            public final boolean LJI(int i, String guideType, Integer num, String toUserGroup, String page) {
                Intrinsics.checkNotNullParameter(guideType, "guideType");
                Intrinsics.checkNotNullParameter(toUserGroup, "toUserGroup");
                Intrinsics.checkNotNullParameter(page, "page");
                return this.LIZ.LJII(guideType, num, toUserGroup, page);
            }
        };
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public int getEnterRoomLinkmicScene() {
        return getReal().getEnterRoomLinkmicScene();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public C17GE getMultiAnchorService() {
        final InterfaceC903290ZOy multiAnchorService = getReal().getMultiAnchorService();
        return new C17GE(multiAnchorService) { // from class: X.17GC
            public final InterfaceC903290ZOy LIZ;

            @Override // X.C17GE
            public final int LIZIZ() {
                return this.LIZ.LIZIZ();
            }

            @Override // X.C17GE
            public final InterfaceC21047617Hz LJ() {
                return this.LIZ.LJ();
            }

            @Override // X.C17GE
            public final InterfaceC304850BqS LJI() {
                return this.LIZ.LJI();
            }

            @Override // X.C17GE
            public final void LJIIIIZZ() {
                this.LIZ.LJIIIIZZ();
            }

            @Override // X.C17GE
            public final InterfaceC1776906qq LJIIJ() {
                return this.LIZ.LJIIJ();
            }

            @Override // X.C17GE
            public final C04S6 LJIIJJI() {
                return this.LIZ.LJIIJJI();
            }

            @Override // X.C17GE
            public final void LLJJIJI() {
                this.LIZ.LLJJIJI();
            }

            @Override // X.C17GE
            public final boolean blockDigg() {
                return this.LIZ.blockDigg();
            }

            @Override // X.C17GE
            public final List<AnchorLinkUser> LJFF() {
                List<IAnchorLinkUserBridge> listLJFF = this.LIZ.LJFF();
                if (listLJFF != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                    Iterator<T> it = listLJFF.iterator();
                    while (it.hasNext()) {
                        FlexModel flexModelLIZ = C21045717Hg.LIZ((FlexModel) it.next());
                        Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser");
                        arrayList.add(flexModelLIZ);
                    }
                    return arrayList;
                }
                return null;
            }

            @Override // X.C17GE
            public final List<AnchorLinkUser> LJII() {
                List<IAnchorLinkUserBridge> listLJII = this.LIZ.LJII();
                if (listLJII != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
                    Iterator<T> it = listLJII.iterator();
                    while (it.hasNext()) {
                        FlexModel flexModelLIZ = C21045717Hg.LIZ((FlexModel) it.next());
                        Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser");
                        arrayList.add(flexModelLIZ);
                    }
                    return arrayList;
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(multiAnchorService, "real");
                this.LIZ = multiAnchorService;
            }

            @Override // X.C17GE
            public final boolean LIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return this.LIZ.LIZ(uid);
            }
        };
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public InterfaceC316780CNd getMultiDataHolder() {
        final InterfaceC1588160rJz revenueLinkDataHolder = getReal().getRevenueLinkDataHolder();
        return new InterfaceC316780CNd(revenueLinkDataHolder) { // from class: X.0rJy
            public final InterfaceC1588160rJz LIZ;

            @Override // X.InterfaceC316780CNd
            public final String LIZ() {
                return this.LIZ.LIZ();
            }

            @Override // X.InterfaceC316780CNd
            public final long LJJJJLL() {
                return this.LIZ.LJJJJLL();
            }

            @Override // X.InterfaceC316780CNd
            public final String LJJJJZI() {
                return this.LIZ.LJJJJZI();
            }

            @Override // X.InterfaceC316780CNd
            public final String LJJJLIIL() {
                return this.LIZ.LJJJLIIL();
            }

            @Override // X.InterfaceC316780CNd
            public final String LJJJLL() {
                return this.LIZ.LJJJLL();
            }

            @Override // X.InterfaceC316780CNd
            public final String LJJJLZIJ() {
                return this.LIZ.LJJJLZIJ();
            }

            @Override // X.InterfaceC316780CNd
            public final long getChannelId() {
                return this.LIZ.getChannelId();
            }

            @Override // X.InterfaceC316780CNd
            public final long getDuration() {
                return this.LIZ.getDuration();
            }

            @Override // X.InterfaceC316780CNd
            public final int getInviteType() {
                return this.LIZ.getInviteType();
            }

            @Override // X.InterfaceC316780CNd
            public final int getMatchType() {
                return this.LIZ.getMatchType();
            }

            @Override // X.InterfaceC316780CNd
            public final String rd() {
                return this.LIZ.rd();
            }

            @Override // X.InterfaceC316780CNd
            public final String LJJJJZ() {
                String strLJJJJZ = this.LIZ.LJJJJZ();
                if (strLJJJJZ == null) {
                    return "0";
                }
                return strLJJJJZ;
            }

            @Override // X.InterfaceC316780CNd
            public final LinkCrossRoomLog d0() {
                InterfaceC1588160rJz interfaceC1588160rJz = this.LIZ;
                Intrinsics.checkNotNullParameter(interfaceC1588160rJz, "<this>");
                LinkCrossRoomLog linkCrossRoomLog = new LinkCrossRoomLog();
                linkCrossRoomLog.LIZ = interfaceC1588160rJz.getChannelId();
                linkCrossRoomLog.setGuestUserId(interfaceC1588160rJz.LJJJJZ());
                linkCrossRoomLog.LIZJ = (int) interfaceC1588160rJz.getDuration();
                linkCrossRoomLog.LIZLLL = interfaceC1588160rJz.sd();
                linkCrossRoomLog.LJ = interfaceC1588160rJz.LJJJJLL();
                linkCrossRoomLog.LJII = interfaceC1588160rJz.td();
                linkCrossRoomLog.LJIIIIZZ = interfaceC1588160rJz.getRequestId();
                linkCrossRoomLog.LIZ(Boolean.valueOf(interfaceC1588160rJz.qd()));
                linkCrossRoomLog.LJFF = interfaceC1588160rJz.getTheme();
                return linkCrossRoomLog;
            }

            {
                Intrinsics.checkNotNullParameter(revenueLinkDataHolder, "real");
                this.LIZ = revenueLinkDataHolder;
            }
        };
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public InterfaceC1430640nDv getPanelService() {
        return getReal().getPanelServiceExternal();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public C0BUY getPerfManager() {
        return getReal().getPerfManager();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public C0CMU getPkService() {
        final InterfaceC1647280srL pkService = getRealInstance().getPkService();
        return new C0CMU(pkService) { // from class: X.17Hp
            public final InterfaceC1663606Wp LIZ;

            @Override // X.C0CMU
            public final C1479660oUz Bc() {
                return this.LIZ.Bc();
            }

            @Override // X.C0CMU
            public final RevPkResult Dc() {
                return this.LIZ.Dc();
            }

            @Override // X.C0CMU
            public final long Ec() {
                return this.LIZ.Ec();
            }

            @Override // X.C0CMU
            public final String LIZ() {
                return this.LIZ.LIZ();
            }

            @Override // X.C0CMU
            public final C316830CNi LJ() {
                return this.LIZ.LJ();
            }

            @Override // X.C0CMU
            public final int LJFF() {
                return this.LIZ.LJFF();
            }

            @Override // X.C0CMU
            public final RevPkState LJII() {
                return this.LIZ.LJII();
            }

            @Override // X.C0CMU
            public final boolean LJJLI() {
                return this.LIZ.LJJLI();
            }

            @Override // X.C0CMU
            public final void LJJLIIIJ() {
                this.LIZ.LJJLIIIJ();
            }

            @Override // X.C0CMU
            public final String getInviteMode() {
                return this.LIZ.getInviteMode();
            }

            @Override // X.C0CMU
            public final boolean isMatching() {
                return this.LIZ.isMatching();
            }

            @Override // X.C0CMU
            public final Room LIZIZ() {
                return (Room) this.LIZ.LIZIZ();
            }

            @Override // X.C0CMU
            public final InterfaceC304830BqQ U2() {
                final InterfaceC21046917Hs interfaceC21046917HsU2 = this.LIZ.U2();
                if (interfaceC21046917HsU2 != null) {
                    return new InterfaceC304830BqQ(interfaceC21046917HsU2) { // from class: X.17Hr
                        public final InterfaceC21046917Hs LIZ;

                        @Override // X.InterfaceC304830BqQ
                        public final boolean LJJLI() {
                            return this.LIZ.LJJLI();
                        }

                        @Override // X.InterfaceC304830BqQ
                        public final boolean LLLF() {
                            return this.LIZ.LLLF();
                        }

                        @Override // X.InterfaceC304830BqQ
                        public final BattleShellConfig getShellConfig() {
                            FlexModel flexModelLIZ;
                            IBattleShellConfig shellConfig = this.LIZ.getShellConfig();
                            if (shellConfig != null) {
                                flexModelLIZ = C21045717Hg.LIZ(shellConfig);
                            } else {
                                flexModelLIZ = null;
                            }
                            return (BattleShellConfig) flexModelLIZ;
                        }

                        {
                            Intrinsics.checkNotNullParameter(interfaceC21046917HsU2, "real");
                            this.LIZ = interfaceC21046917HsU2;
                        }
                    };
                }
                return null;
            }

            @Override // X.C0CMU
            public final User V2() {
                IBaseUser iBaseUserV2 = this.LIZ.V2();
                if (iBaseUserV2 instanceof User) {
                    return (User) iBaseUserV2;
                }
                return null;
            }

            @Override // X.C0CMU
            public final MultiLiveCoreInfo LLLLLLIL() {
                FlexModel flexModelLIZ;
                IMultiLiveCoreInfo iMultiLiveCoreInfoLLLLLLIL = this.LIZ.LLLLLLIL();
                if (iMultiLiveCoreInfoLLLLLLIL != null) {
                    flexModelLIZ = C21045717Hg.LIZ(iMultiLiveCoreInfoLLLLLLIL);
                } else {
                    flexModelLIZ = null;
                }
                return (MultiLiveCoreInfo) flexModelLIZ;
            }

            @Override // X.C0CMU
            public final MultiRtcInfo T2() {
                FlexModel flexModelLIZ;
                IMultiRtcInfoBridge iMultiRtcInfoBridgeT2 = this.LIZ.T2();
                if (iMultiRtcInfoBridgeT2 != null) {
                    flexModelLIZ = C21045717Hg.LIZ(iMultiRtcInfoBridgeT2);
                } else {
                    flexModelLIZ = null;
                }
                return (MultiRtcInfo) flexModelLIZ;
            }

            @Override // X.C0CMU
            public final void LJIIIZ(FragmentActivity fragmentActivity) {
                this.LIZ.Hc(fragmentActivity);
            }

            @Override // X.C0CMU
            public final void W2(boolean z) {
                this.LIZ.W2(z);
            }

            @Override // X.C0CMU
            public final void X2(boolean z) {
                this.LIZ.X2(z);
            }

            {
                Intrinsics.checkNotNullParameter(pkService, "real");
                this.LIZ = pkService;
            }

            @Override // X.C0CMU
            public final void LIZJ(Observer<Long> newObserver) {
                Intrinsics.checkNotNullParameter(newObserver, "newObserver");
                this.LIZ.LIZJ(newObserver);
            }

            @Override // X.C0CMU
            public final void LIZLLL(Observer<Long> newObserver) {
                Intrinsics.checkNotNullParameter(newObserver, "newObserver");
                this.LIZ.LIZLLL(newObserver);
            }

            @Override // X.C0CMU
            public final void LJI(Observer<RevPkState> newObserver) {
                Intrinsics.checkNotNullParameter(newObserver, "newObserver");
                this.LIZ.LJI(newObserver);
            }

            @Override // X.C0CMU
            public final void LJIIIIZZ(Observer<RevPkState> newObserver) {
                Intrinsics.checkNotNullParameter(newObserver, "newObserver");
                this.LIZ.LJIIIIZZ(newObserver);
            }

            @Override // X.C0CMU
            public final HashMap<String, String> h1(String targetUid) {
                Intrinsics.checkNotNullParameter(targetUid, "targetUid");
                return this.LIZ.h1(targetUid);
            }

            @Override // X.C0CMU
            public final void Cc(boolean z, Boolean bool, List list, String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                this.LIZ.Cc(z, bool, list, tag);
            }
        };
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public Class<? extends Widget> getProfitWidgetClass() {
        return getReal().getProfitInteractionWidgetClass();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public InterfaceC1641120shP getRegionService() {
        return getReal().getLinkRegionServiceExternal();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public long getRevLinkControlLoadTs() {
        return getReal().getRevLinkControlLoadTs();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public Class<? extends Widget> getTicketWidgetClass() {
        return getReal().getAnchorTicketWidgetClass();
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public C0CPA getRtcService() {
        final InterfaceC20862716di rtcService = getReal().getRtcService();
        if (rtcService != null) {
            return new C0CPA(rtcService) { // from class: X.170Y
                public final InterfaceC20862716di LIZIZ;

                @Override // X.C0CPA
                public final C20933116p4 LJLJLJ() {
                    C20991216yR c20991216yRLJLJLJ = this.LIZIZ.LJLJLJ();
                    if (c20991216yRLJLJLJ != null) {
                        return new C20933116p4(c20991216yRLJLJLJ);
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(rtcService, "real");
                    this.LIZIZ = rtcService;
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public List<InterfaceC908010Zcy> getInteractFeedViewImCaches() {
        List<InterfaceC21057717Lw> interactFeedViewImCaches = getReal().getInteractFeedViewImCaches();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC21057717Lw interfaceC21057717Lw : interactFeedViewImCaches) {
            Intrinsics.checkNotNull(interfaceC21057717Lw);
            arrayList.add(new C21057617Lv(interfaceC21057717Lw));
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void leaveLivePlay(LivePlayScope livePlayScope) {
        getReal().leaveLivePlay(livePlayScope);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyAudienceSelfJoin(boolean z) {
        getReal().notifyAudienceSelfJoin(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyCleanModeChanged(int i) {
        getReal().notifyCleanModeChanged(i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyIsCleanModeChanged(boolean z) {
        getReal().notifyIsCleanModeChanged(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyPauseStatus(int i) {
        getReal().notifyPauseStatus(i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyPkAnchorSilenceStatus(boolean z) {
        getReal().notifyPkAnchorSilenceStatus(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyPkRenderWidth(int i) {
        getReal().notifyPkRenderWidth(i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyRtcData(String str) {
        getReal().notifyRtcData(str);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyStopLive(int i) {
        getReal().notifyStopLive(i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void onAudienceJoinGuestLink(boolean z) {
        getReal().onAudienceJoinGuestLink(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void onAudienceJoinSelfLink(boolean z) {
        getReal().onAudienceJoinSelfLink(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void onMultiAnchorStateChange(int i) {
        getReal().onMultiAnchorStateChange(i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void receiveChorusMessage(IChorusMessageBridge iChorusMessageBridge) {
        getReal().receiveChorusMessage(iChorusMessageBridge);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void setEnterRoomTime(long j) {
        getReal().setEnterRoomTime(j);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void setSkipRoomStatsSync(boolean z) {
        getReal().setSkipRoomStatsSync(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateAudienceMemberCount(long j) {
        getReal().updateAudienceMemberCount(j);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateEnterRoomViewMock(boolean z) {
        getReal().updateEnterRoomViewMock(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateFirstFrameSei(String str) {
        getReal().updateFirstFrameSei(str);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateInteractAnchorParam(String str) {
        getReal().updateInteractAnchorParam(str);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateInteractLayoutShow(boolean z) {
        getReal().updateInteractLayoutShow(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateKeyboardStatus(boolean z) {
        getReal().updateKeyboardStatus(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateLoad0Ts(long j) {
        getReal().updateLoad0Ts(j);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateLoad1Ts(long j) {
        getReal().updateLoad1Ts(j);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateMicRoomAnchorStatus(int i) {
        getReal().updateMicRoomAnchorStatus(i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updatePortrait(boolean z) {
        getReal().updatePortrait(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateStableMode(boolean z) {
        getReal().updateStableMode(z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public boolean isSpatialAudioEnable(int i) {
        return getReal().isSpatialAudioEnable(i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void loadAnchorLinkContextWidget(WidgetManager widgetManager) {
        ((ILiveRevLinkLayerService) C1486650ogG.LIZJ(ILiveRevLinkLayerService.class)).loadAnchorLinkContextWidget(widgetManager);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateLiveMode(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        getReal().updateLiveMode(liveMode);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public LivePlayScope enterLivePlay(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC20897416jJ real = getReal();
        C21041117Fm c21041117Fm = (C21041117Fm) dataCenter.get("data_platform_ref", (String) null);
        if (c21041117Fm == null) {
            c21041117Fm = new C21041117Fm(dataCenter);
            dataCenter.lambda$put$1("data_platform_ref", c21041117Fm);
        }
        return real.enterLivePlay(c21041117Fm);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void markAddPkBackground(LivePlayScope livePlayScope, boolean z) {
        getReal().markAddPkBackground(livePlayScope, z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void notifyRenderSizeChanged(int i, int i2) {
        getReal().notifyRenderSizeChanged(i, i2);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateEnterParams(LivePlayScope livePlayScope, long j) {
        getReal().updateEnterParams(livePlayScope, j);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateInteractMarginTop(LivePlayScope livePlayScope, int i) {
        getReal().updateInteractMarginTop(livePlayScope, i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updatePkLeftMargin(LivePlayScope livePlayScope, int i) {
        getReal().updatePkLeftMargin(livePlayScope, i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updatePkMovedMarginTop(LivePlayScope livePlayScope, int i) {
        getReal().updatePkMovedMarginTop(livePlayScope, i);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateVideoHeight(LivePlayScope livePlayScope, int i, int i2) {
        getReal().updateVideoHeight(livePlayScope, i, i2);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updatePushStreamInfo(double d, double d2, double d3) {
        getReal().updatePushStreamInfo(d, d2, d3);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public AnonymousClass0610 createRevMultiControlWidget(InterfaceC20865516eA callback, ViewGroup viewGroup, Boolean bool, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return getReal().createRevMultiControlWidget(callback, viewGroup, bool, z);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public IInteractFeedView getInteractFeedView(Context context, SeiAppData seiAppData, int i, IFeedRevenueContext iFeedRevenueContext) {
        FeedRevenueContextImpl feedRevenueContextImpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        InterfaceC20897416jJ real = getReal();
        C21042117Fw c21042117Fw = new C21042117Fw(seiAppData);
        if (iFeedRevenueContext != null) {
            feedRevenueContextImpl = new FeedRevenueContextImpl(iFeedRevenueContext);
        } else {
            feedRevenueContextImpl = null;
        }
        C17M1 interactFeedView = real.getInteractFeedView(context, c21042117Fw, i, feedRevenueContextImpl);
        if (interactFeedView == null) {
            return null;
        }
        return new IInteractFeedViewImpl(interactFeedView);
    }

    @Override // com.bytedance.android.live.link.ILinkServiceExternal
    public void updateFeedParams(LivePlayScope livePlayScope, int i, int i2, int i3, long j) {
        getReal().updateFeedParams(livePlayScope, i, i2, i3, j);
    }
}
