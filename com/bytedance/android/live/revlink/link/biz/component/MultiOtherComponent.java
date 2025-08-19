package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20975316vs;
import X.C0AUU;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C14P7;
import X.C17AR;
import X.C17G4;
import X.C20864816e3;
import X.C20867316eS;
import X.C20868316ec;
import X.C20876516fw;
import X.C20877116g2;
import X.C20885516hO;
import X.C20891416iL;
import X.C20893216id;
import X.C20894116im;
import X.C20894916iu;
import X.C20898216jR;
import X.C20899416jd;
import X.C20899516je;
import X.C20899616jf;
import X.C20899816jh;
import X.C20900316jm;
import X.C20902216k5;
import X.C20906016kh;
import X.C20906116ki;
import X.C20908116l2;
import X.C20908716l8;
import X.C20939316q4;
import X.C20941616qR;
import X.C20944116qq;
import X.C20964416u7;
import X.C20971216vD;
import X.C20991216yR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641590siA;
import X.InterfaceC20862716di;
import X.InterfaceC20867216eR;
import X.InterfaceC20888816hv;
import X.InterfaceC20896516jA;
import X.InterfaceC20899716jg;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20920216mz;
import X.InterfaceC20941316qO;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IMultiAnchorLinkmicRtcLiveCoreData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MultiOtherComponent extends C20908116l2 implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC20896516jA b;
    public final InterfaceC1641590siA c;
    public final C20899516je d;
    public final C20893216id e;
    public final C20908716l8 f;
    public final C20885516hO g;
    public final InterfaceC1487320ohL h;
    public final C20894116im i;
    public final String j;
    public final CompositeDisposable k;
    public final C17G4 l;

    /* renamed from: m, reason: collision with root package name */
    public final IRoom f6136m;
    public boolean n;
    public AObjectS180S0100000_43 o;
    public C20894916iu p;
    public AbstractC20975316vs q;
    public final C20899616jf r;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [X.16iu, X.16q7] */
    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        Integer numValueOf;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJLJLI;
        NextLiveData<AbstractC20975316vs> uiLayout;
        InterfaceC20908616l7 interfaceC20908616l7LJJJJLL;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        C20902216k5 c20902216k5A2;
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        List<IAnchorLinkUser> onlineUserList;
        C20876516fw c20876516fwD1;
        IClientAttachedInfo iClientAttachedInfo;
        IBattleAttachedInfo iBattleAttachedInfo;
        C20900316jm.LJJIIZ(this).LJIJ(this.r);
        DisposableKt.bind(this.e.YN0().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new MultiOtherComponent$attach$1(this), 537)), this.k);
        this.a.LLJJIJIL().d00();
        this.d.p = System.currentTimeMillis();
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.hC(7, this);
        }
        Integer numValueOf2 = null;
        if (!C20898216jR.LIZ(this.a) && !C20864816e3.LIZ()) {
            C20906016kh c20906016khLJJIZ = C20900316jm.LJJIZ(this);
            C20891416iL c20891416iLLJJIJIIJIL = C20900316jm.LJJIJIIJIL(this);
            if (c20891416iLLJJIJIIJIL != null) {
                iClientAttachedInfo = c20891416iLLJJIJIIJIL.LIZJ;
            } else {
                iClientAttachedInfo = null;
            }
            C20891416iL c20891416iLLJJIJIIJIL2 = C20900316jm.LJJIJIIJIL(this);
            if (c20891416iLLJJIJIIJIL2 != null) {
                iBattleAttachedInfo = c20891416iLLJJIJIIJIL2.LIZLLL;
            } else {
                iBattleAttachedInfo = null;
            }
            c20906016khLJJIZ.LIZ(iBattleAttachedInfo, iClientAttachedInfo, null);
        }
        C20877116g2 c20877116g2LJIILLIIL = C20900316jm.LJIILLIIL(this);
        C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
        c20877116g2LJIILLIIL.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c20906116kiLJIILJJIL != null) {
            C20877116g2.LIZ(linkedHashMap, c20906116kiLJIILJJIL);
        }
        linkedHashMap.put("link_type", "multi_anchor");
        InterfaceC20901816k1 interfaceC20901816k1 = c20877116g2LJIILLIIL.LIZIZ;
        if (interfaceC20901816k1 != null && (c20876516fwD1 = interfaceC20901816k1.d1()) != null) {
            numValueOf = Integer.valueOf(c20876516fwD1.i);
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("multi_link_times", String.valueOf(numValueOf));
        InterfaceC20901816k1 interfaceC20901816k12 = c20877116g2LJIILLIIL.LIZIZ;
        if (interfaceC20901816k12 != null && (c20902216k5A2 = interfaceC20901816k12.A2()) != null && (interfaceC20941316qOLIZ = c20902216k5A2.LIZ()) != null && (onlineUserList = interfaceC20941316qOLIZ.getOnlineUserList()) != null) {
            numValueOf2 = Integer.valueOf(onlineUserList.size());
        }
        linkedHashMap.put("server_anchor_cnt", String.valueOf(numValueOf2));
        InterfaceC20901816k1 interfaceC20901816k13 = c20877116g2LJIILLIIL.LIZIZ;
        if (interfaceC20901816k13 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k13.LJJZZIII()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) != null) {
            linkedHashMap.put("rtc_anchor_cnt", String.valueOf(c20991216yRLJLJLJ.LJJIFFI().LJIIIZ().size()));
        }
        c20877116g2LJIILLIIL.LIZIZ(linkedHashMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_enter_connection", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            c20877116g2LJIILLIIL.LIZJ("livesdk_rd_enter_connection", linkedHashMap);
            this.a.LLJJIJIL().dl0(false);
            DisposableKt.bind(C17AR.LJIIIIZZ(this.d.z, new MultiOtherComponent$attach$2(this)), this.k);
            C20941616qR c20941616qRLJJIJIL = C20900316jm.LJJIJIL(this);
            if (c20941616qRLJJIJIL != null && C20964416u7.LIZJ(c20941616qRLJJIJIL.LIZIZ) && (interfaceC20908616l7LJJJJLL = C20900316jm.LJJJJLL(this)) != null) {
                interfaceC20908616l7LJJJJLL.OF(true);
            }
            this.d.p = System.currentTimeMillis();
            this.g.LIZIZ();
            C20900316jm.LJJIIZ(this).LIZJ(4, "multi_anchor_link_widget_create");
            C20893216id c20893216id = this.e;
            DisposableKt.bind(((InterfaceC1162204Zt) c20893216id.g.LIZ(c20893216id, C20893216id.z[4])).onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(143), 520)), this.k);
            InterfaceC20899716jg perfManager = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager();
            perfManager.LJIIIIZZ();
            perfManager.LIZJ("multi_linker");
            C20906116ki c20906116kiLJIILJJIL2 = C20900316jm.LJIILJJIL(this);
            if (c20906116kiLJIILJJIL2 != null && c20906116kiLJIILJJIL2.LJ) {
                this.n = true;
            }
            AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 96);
            InterfaceC20900716jq interfaceC20900716jq = this.a;
            if (interfaceC20900716jq != null && (uiLayout = interfaceC20900716jq.getUiLayout()) != null) {
                uiLayout.observeForever(aObjectS180S0100000_43);
            }
            this.o = aObjectS180S0100000_43;
            ?? r1 = new C20868316ec() { // from class: X.16iu
                @Override // X.C20868316ec, X.InterfaceC20939616q7
                public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) throws JSONException {
                    Intrinsics.checkNotNullParameter(list, "list");
                    RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC210086172z.class);
                    if (objLJFF2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("eventName", "revlink_online_update");
                        jSONObject.put("online_cnt", ((CopyOnWriteArrayList) list).size());
                        jSONObject.put(Scene.SCENE_SERVICE, i);
                        ((InterfaceC210086172z) objLJFF2).sendEventToAllJsBridges("H5_revenueInteractData", jSONObject);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ICommonHybridService");
                }
            };
            InterfaceC20900716jq interfaceC20900716jq2 = this.a;
            if (interfaceC20900716jq2 != null && (anchorLinkUserCenterV2LJJLJLI = interfaceC20900716jq2.LJJLJLI()) != 0) {
                anchorLinkUserCenterV2LJJLJLI.LJIJ(r1);
            }
            this.p = r1;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x056d  */
    @Override // X.InterfaceC20523115Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void detach() {
        /*
            Method dump skipped, instructions count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiOtherComponent.detach():void");
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void o(C14P7 joinChannelParams, Throwable th) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        super.o(joinChannelParams, th);
        C20900316jm.LJJJJI(this).LJJ(joinChannelParams.LIZLLL, joinChannelParams.LIZ, C20867316eS.LIZ(joinChannelParams.LJ), th);
        C20900316jm.LJJLIL(this).LIZJ("linkmic/join_channel/", new C20899416jd(0, 0, 0, 7, null, 0, 0, null, null, null, null, 4087), th, C20867316eS.LIZ(joinChannelParams.LJ));
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void F(C14P7 joinChannelParams, ExtraResponse<IAnchorJoinChannelResultBridge, Extra> response) throws JSONException {
        C20944116qq c20944116qq;
        List<? extends IAnchorLinkUser> list;
        List<IAnchorLinkUser> anchorUserList;
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        Intrinsics.checkNotNullParameter(response, "response");
        IAnchorJoinChannelResultBridge iAnchorJoinChannelResultBridge = response.LIZJ;
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
        long j = joinChannelParams.LIZ;
        int i = joinChannelParams.LIZLLL;
        long jLIZ = C20867316eS.LIZ(joinChannelParams.LJ);
        c20939316q4LJJJJI.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_channel_id", Long.valueOf(j));
        linkedHashMap.put("match_type", Integer.valueOf(i));
        c20939316q4LJJJJI.LIZ(linkedHashMap);
        c20939316q4LJJJJI.LJJJI(jLIZ, "anchor_join_channel_success", linkedHashMap);
        C20900316jm.LJJLIL(this).LJ("linkmic/join_channel/", new C20899416jd(0, 0, 0, 7, null, 0, 0, null, null, null, null, 4087), C20867316eS.LIZ(joinChannelParams.LJ));
        C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
        if (c20906116kiLJIILJJIL != null && (c20944116qq = c20906116kiLJIILJJIL.LJIILLIIL) != null) {
            IMultiAnchorLinkmicRtcLiveCoreData iMultiAnchorLinkmicRtcLiveCoreDataLIZ = C0AUU.LIZ(iAnchorJoinChannelResultBridge);
            if (iMultiAnchorLinkmicRtcLiveCoreDataLIZ != null && (anchorUserList = iMultiAnchorLinkmicRtcLiveCoreDataLIZ.getAnchorUserList()) != null) {
                list = CollectionsKt___CollectionsKt.toList(anchorUserList);
            } else {
                list = null;
            }
            c20944116qq.LIZIZ(list);
        }
        this.a.LLJJIJIL().RJ(new C20899816jh(7));
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.16jf] */
    public MultiOtherComponent(InterfaceC20900716jq context, MultiRTCBizComponent rtcBizComponent, InterfaceC20896516jA linkInternalDataSet, InterfaceC1641590siA messageService, RevLinkDomainAnchorService domainAnchorService, C20899516je bizDataContext, C20893216id linkContext, C20908716l8 chorusComponent, C20885516hO multiPkScopeService, InterfaceC1487320ohL roomService, C20971216vD streamMixManagerService, C20894116im pkContextHolder) {
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcBizComponent, "rtcBizComponent");
        Intrinsics.checkNotNullParameter(linkInternalDataSet, "linkInternalDataSet");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(domainAnchorService, "domainAnchorService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(chorusComponent, "chorusComponent");
        Intrinsics.checkNotNullParameter(multiPkScopeService, "multiPkScopeService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        this.a = context;
        this.b = linkInternalDataSet;
        this.c = messageService;
        this.d = bizDataContext;
        this.e = linkContext;
        this.f = chorusComponent;
        this.g = multiPkScopeService;
        this.h = roomService;
        this.i = pkContextHolder;
        this.j = "MultiOtherComponent";
        this.k = new CompositeDisposable();
        this.l = roomService.getRoomContext();
        IRoomBase iRoomBaseSF0 = roomService.getRoomContext().sF0();
        if (iRoomBaseSF0 instanceof IRoom) {
            iRoom = (IRoom) iRoomBaseSF0;
        } else {
            iRoom = null;
        }
        this.f6136m = iRoom;
        this.r = new C20868316ec() { // from class: X.16jf
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                if (!list.isEmpty()) {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                    int size = copyOnWriteArrayList.size();
                    C20899516je c20899516je = this.a.d;
                    if (size > c20899516je.o) {
                        c20899516je.o = copyOnWriteArrayList.size();
                    }
                }
            }
        };
    }
}
