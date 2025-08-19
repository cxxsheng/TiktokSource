package X;

import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.control.launchcontext.PkAnchorLaunchType;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16in, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20894216in implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final C20895516j0 b;
    public final InterfaceC20923716nY c;
    public final String d;
    public final CompositeDisposable e;
    public final C170R f;
    public AObjectS180S0100000_43 g;
    public C20894816it h;
    public AbstractC20975316vs i;
    public final AObjectS180S0100000_43 j;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.16it, X.16q7] */
    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        PkAnchorLaunchType pkAnchorLaunchType;
        boolean zM6;
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJLJLI;
        NextLiveData<AbstractC20975316vs> uiLayout;
        InterfaceC20912116lg interfaceC20912116lgLJJL;
        LiveData<AbstractC20930516oe> liveDataN61;
        IPKLinkBizDataService iPKLinkBizDataServiceM2;
        C20944816qx c20944816qxA71;
        boolean z;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = C20900316jm.LJJLIIIIJ(this).LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null) {
            iPKLinkBizDataServiceLJIIIZ.GD0();
        }
        InterfaceC20894716is interfaceC20894716isLJIIJ = C20900316jm.LJJLIIIIJ(this).LJIIJ();
        if (interfaceC20894716isLJIIJ != null) {
            interfaceC20894716isLJIIJ.S81(C20907016kr.LIZJ);
        }
        C20877116g2 c20877116g2LJIILLIIL = C20900316jm.LJIILLIIL(this);
        C20892516iW c20892516iWLJJJLZIJ = C20900316jm.LJJJLZIJ(this);
        if (c20892516iWLJJJLZIJ != null) {
            pkAnchorLaunchType = c20892516iWLJJJLZIJ.LIZJ;
        } else {
            pkAnchorLaunchType = null;
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL = C20900316jm.LJJJLL(this);
        if (iPKLinkBizDataServiceLJJJLL != null) {
            zM6 = iPKLinkBizDataServiceLJJJLL.m6();
        } else {
            zM6 = false;
        }
        c20877116g2LJIILLIIL.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link_type", "couple_pk");
        linkedHashMap.put("with_audience", String.valueOf(zM6));
        InterfaceC20901816k1 interfaceC20901816k1 = c20877116g2LJIILLIIL.LIZIZ;
        if (interfaceC20901816k1 != null) {
            iPKLinkBizDataServiceM = interfaceC20901816k1.m();
        } else {
            iPKLinkBizDataServiceM = null;
        }
        if (iPKLinkBizDataServiceM != null && (c20944816qxA71 = iPKLinkBizDataServiceM.A71()) != null) {
            if (!c20944816qxA71.LIZIZ && !c20944816qxA71.LIZJ) {
                z = false;
            } else {
                z = true;
            }
            linkedHashMap.put("rival_with_audience", String.valueOf(z));
        }
        linkedHashMap.put("connection_enter_from", String.valueOf(pkAnchorLaunchType));
        InterfaceC20901816k1 interfaceC20901816k12 = c20877116g2LJIILLIIL.LIZIZ;
        if (interfaceC20901816k12 != null && (iPKLinkBizDataServiceM2 = interfaceC20901816k12.m()) != null) {
            linkedHashMap.put("match_type", String.valueOf(iPKLinkBizDataServiceM2.Bf().LIZ));
            linkedHashMap.put("invitee_list", UserListInviteType.LIZ(iPKLinkBizDataServiceM2.Bf().LIZIZ, null));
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
            this.a.LLJJIJIL().l00();
            C21000516zw c21000516zw = C21000516zw.LIZ;
            C17H1 c17h1LIZJ = c21000516zw.LIZJ();
            Intrinsics.checkNotNullParameter(c17h1LIZJ, "<this>");
            if ((!c17h1LIZJ.getEnable() || !c17h1LIZJ.getDegradeEnable() || !c17h1LIZJ.getMixDegradeEnable()) && ((Boolean) C21000516zw.LIZJ.getValue(c21000516zw, C21000516zw.LIZIZ[0])).booleanValue()) {
                this.a.getCommonService().LJII().LIZ();
            }
            ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager().LIZJ("pk");
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJJIIZ.getValue(c21000716zy, C21000716zy.LIZIZ[28])).booleanValue() && (interfaceC20912116lgLJJL = C20900316jm.LJJL(this)) != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null) {
                liveDataN61.observeForever(this.j);
            }
            C20883716h6 c20883716h6 = C20900316jm.LJJLIIIJJI(this).LIZJ;
            if (c20883716h6 != null) {
                c20883716h6.LIZIZ();
            }
            C20883816h7.LIZ();
            this.a.getPerformanceMonitor().LIZ();
            AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, 112);
            InterfaceC20900716jq interfaceC20900716jq = this.a;
            if (interfaceC20900716jq != null && (uiLayout = interfaceC20900716jq.getUiLayout()) != null) {
                uiLayout.observeForever(aObjectS180S0100000_43);
            }
            this.g = aObjectS180S0100000_43;
            ?? r1 = new C20868316ec() { // from class: X.16it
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
            this.h = r1;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        Map<String, String> mapBl1;
        AbstractC20894516iq source;
        boolean zM6;
        PkAnchorLaunchType pkAnchorLaunchType;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String strSf1;
        InterfaceC20900716jq interfaceC20900716jq;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJLJLI;
        InterfaceC20900716jq interfaceC20900716jq2;
        NextLiveData<AbstractC20975316vs> uiLayout;
        C20883916h8 c20883916h8;
        InterfaceC20912116lg interfaceC20912116lg;
        MutableLiveData mutableLiveDataRy0;
        LiveData<AbstractC20930516oe> liveDataN61;
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        IPKLinkBizDataService iPKLinkBizDataServiceM2;
        NextLiveData<Boolean> nextLiveDataIF0;
        Boolean value;
        NextLiveData<Boolean> nextLiveDataZN0;
        Boolean value2;
        this.e.clear();
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = C20900316jm.LJJLIIIIJ(this).LJIIIZ();
        if (iPKLinkBizDataServiceLJIIIZ != null) {
            iPKLinkBizDataServiceLJIIIZ.Nk();
        }
        C14OB c14obUH = this.a.uH();
        C20953416sL c20953416sLLJJLJ = C20900316jm.LJJLJ(this);
        if (c20953416sLLJJLJ != null) {
            mapBl1 = c20953416sLLJJLJ.bl1();
        } else {
            mapBl1 = null;
        }
        c14obUH.d5(1, mapBl1);
        InterfaceC20894716is interfaceC20894716isLJIIJ = C20900316jm.LJJLIIIIJ(this).LJIIJ();
        if (interfaceC20894716isLJIIJ == null || (source = interfaceC20894716isLJIIJ.nD0()) == null) {
            source = C20907016kr.LIZJ;
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL = C20900316jm.LJJJLL(this);
        if (iPKLinkBizDataServiceLJJJLL != null) {
            zM6 = iPKLinkBizDataServiceLJJJLL.m6();
        } else {
            zM6 = false;
        }
        C20877116g2 c20877116g2LJIILLIIL = C20900316jm.LJIILLIIL(this);
        long jCurrentTimeMillis = System.currentTimeMillis() - 0;
        C20892516iW c20892516iWLJJJLZIJ = C20900316jm.LJJJLZIJ(this);
        if (c20892516iWLJJJLZIJ != null) {
            pkAnchorLaunchType = c20892516iWLJJJLZIJ.LIZJ;
        } else {
            pkAnchorLaunchType = null;
        }
        InterfaceC20896516jA interfaceC20896516jAY = this.a.y();
        c20877116g2LJIILLIIL.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link_type", "couple_pk");
        linkedHashMap.put("link_duration", String.valueOf(jCurrentTimeMillis / 1000));
        linkedHashMap.put("leave_source", source.toString());
        linkedHashMap.put("connection_enter_from", String.valueOf(pkAnchorLaunchType));
        linkedHashMap.put("enter_with_audience", String.valueOf(zM6));
        if (interfaceC20896516jAY != null && (nextLiveDataZN0 = interfaceC20896516jAY.zN0()) != null && (value2 = nextLiveDataZN0.getValue()) != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        linkedHashMap.put("leave_with_audience", String.valueOf(zBooleanValue));
        if (interfaceC20896516jAY != null && (nextLiveDataIF0 = interfaceC20896516jAY.IF0()) != null && (value = nextLiveDataIF0.getValue()) != null) {
            zBooleanValue2 = value.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        linkedHashMap.put("leave_rival_with_audience", String.valueOf(zBooleanValue2));
        InterfaceC20901816k1 interfaceC20901816k1 = c20877116g2LJIILLIIL.LIZIZ;
        if (interfaceC20901816k1 != null && (iPKLinkBizDataServiceM2 = interfaceC20901816k1.m()) != null) {
            linkedHashMap.put("match_type", String.valueOf(iPKLinkBizDataServiceM2.Bf().LIZ));
            linkedHashMap.put("invitee_list", UserListInviteType.LIZ(iPKLinkBizDataServiceM2.Bf().LIZIZ, null));
        }
        c20877116g2LJIILLIIL.LIZIZ(linkedHashMap);
        InterfaceC20901816k1 interfaceC20901816k12 = c20877116g2LJIILLIIL.LIZIZ;
        if (interfaceC20901816k12 == null || (iPKLinkBizDataServiceM = interfaceC20901816k12.m()) == null || (strSf1 = iPKLinkBizDataServiceM.sf1()) == null) {
            strSf1 = "";
        }
        linkedHashMap.put("connection_type", strSf1);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager scopeManager = ScopeManager.LIZ;
        scopeManager.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_leave_connection", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            c20877116g2LJIILLIIL.LIZJ("livesdk_rd_leave_connection", linkedHashMap);
            this.a.LLJJIJIL().RJ(new C20899816jh(8));
            this.a.getCommonService().LJII().LIZIZ();
            InterfaceC20919616mt interfaceC20919616mtLJJJLIIL = C20900316jm.LJJJLIIL(this);
            if (interfaceC20919616mtLJJJLIIL != null) {
                interfaceC20919616mtLJJJLIIL.reset();
            }
            this.a.y().sk1().setValue(new C20881216gh(1, this.b.g, false, 4));
            ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager().LIZJ("default");
            InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
            if (interfaceC20912116lgLJJL != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null) {
                liveDataN61.removeObserver(this.j);
            }
            C20953416sL c20953416sLLJJLJ2 = C20900316jm.LJJLJ(this);
            if (c20953416sLLJJLJ2 != null) {
                c20953416sLLJJLJ2.fl1();
            }
            this.a.getPerformanceMonitor().LIZIZ();
            scopeManager.getClass();
            InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(ScopeManager.LJ, RevenueInstanceScope.class);
            if (interfaceC1530005s7LIZJ != null && (c20883916h8 = (C20883916h8) ScopeManager.LJFF(interfaceC1530005s7LIZJ, C20883916h8.class)) != null && (interfaceC20912116lg = c20883916h8.c) != null && (mutableLiveDataRy0 = interfaceC20912116lg.ry0()) != null) {
                mutableLiveDataRy0.removeObserver(c20883916h8.g);
            }
            AObjectS180S0100000_43 aObjectS180S0100000_43 = this.g;
            if (aObjectS180S0100000_43 != null && (interfaceC20900716jq2 = this.a) != null && (uiLayout = interfaceC20900716jq2.getUiLayout()) != null) {
                uiLayout.removeObserver(aObjectS180S0100000_43);
            }
            C20894816it c20894816it = this.h;
            if (c20894816it != null && (interfaceC20900716jq = this.a) != null && (anchorLinkUserCenterV2LJJLJLI = interfaceC20900716jq.LJJLJLI()) != null) {
                anchorLinkUserCenterV2LJJLJLI.LJII(c20894816it);
            }
            this.g = null;
            this.h = null;
            this.i = null;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public C20894216in(InterfaceC20900716jq context, C20971216vD streamMixManagerService, C20895516j0 bizDataContext, InterfaceC20923716nY rtcManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        this.a = context;
        this.b = bizDataContext;
        this.c = rtcManager;
        this.d = "DoubleOtherComponent";
        this.e = new CompositeDisposable();
        this.f = new C170R(rtcManager);
        this.j = new AObjectS180S0100000_43(this, 113);
    }
}
