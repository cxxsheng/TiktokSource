package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20908816l9 extends C20908116l2 implements InterfaceC20888816hv, InterfaceC20950116ro {
    public final InterfaceC20900716jq a;
    public final InterfaceC20951616s3 b;
    public final InterfaceC20923716nY c;
    public final Function2<Boolean, Boolean, Unit> d;
    public final String e;
    public final CompositeDisposable f;
    public boolean g;
    public boolean h;
    public boolean i;

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void G(C20908016l1 leaveParams, ExtraResponse<ILinkLeaveResultBridge, Extra> extraResponse) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
    }

    @Override // X.InterfaceC20950116ro
    public final void LIZ() {
    }

    @Override // X.InterfaceC20950116ro
    public final void LIZLLL(boolean z, boolean z2) {
    }

    @Override // X.InterfaceC20950116ro
    public final void LJ(String str, boolean z, C20909316lE source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.e;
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

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.Xd1(7, this);
        }
        this.f.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        String str;
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.hC(7, this);
        }
        C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
        boolean z = false;
        if (chorusService != null && chorusService.LJ()) {
            InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
            if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.OJ0(C20900316jm.LJJLIIIIJ(this).LIZJ())) {
                str = "2";
            } else {
                C670470QBm chorusService2 = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
                if (chorusService2 != null && chorusService2.LIZLLL() == 1) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
            }
            InterfaceC20971716vI interfaceC20971716vILJJLIIIJ = C20900316jm.LJJLIIIJ(this);
            if (interfaceC20971716vILJJLIIIJ != null) {
                interfaceC20971716vILJJLIIIJ.LIZ("double_mute_status", str);
            }
            this.h = true;
            C670470QBm chorusService3 = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService3 != null && chorusService3.LIZLLL() == 1) {
                z = true;
            }
            this.i = z;
        }
        DisposableKt.bind(this.b.LIZLLL(this), this.f);
    }

    public final void LJFF(int i, long j, boolean z) {
        String str;
        String str2;
        String string;
        IChorusInfo iChorusInfoLIZJ;
        C20906116ki c20906116kiLJIILJJIL;
        if (i == 2 && (c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this)) != null && c20906116kiLJIILJJIL.LJ && !this.g) {
            this.g = true;
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("channel_id", String.valueOf(C20900316jm.LJJIJLIJ(this).LIZ()));
        linkedHashMap.put("anchor_connect_status", "2");
        linkedHashMap.put("invite_mode", "connection");
        String str3 = "0";
        linkedHashMap.put("is_oncemore", "0");
        linkedHashMap.put("room_status", "connection");
        C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
        if (chorusService != null && chorusService.LIZLLL() == 1) {
            str = "leader";
        } else {
            str = "follower";
        }
        linkedHashMap.put("role_type", str);
        if (i != 1) {
            if (i != 2) {
                str2 = "disconnect";
            } else {
                str2 = "join";
            }
        } else {
            str2 = "shut_down";
        }
        linkedHashMap.put("over_type", str2);
        if (z) {
            str3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_active", str3);
        linkedHashMap.put("chorus_time", String.valueOf(j));
        C670470QBm chorusService2 = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
        if (chorusService2 == null || (iChorusInfoLIZJ = chorusService2.LIZJ()) == null || (string = Long.valueOf(iChorusInfoLIZJ.getChorusId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("chorus_id", string);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C20900316jm.LJIJJ(this).LIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_chorus_over", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public C20908816l9(InterfaceC20900716jq context, C20951716s4 muteManager, InterfaceC20923716nY rtcManager, Function2 setChorusMute) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(muteManager, "muteManager");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(setChorusMute, "setChorusMute");
        this.a = context;
        this.b = muteManager;
        this.c = rtcManager;
        this.d = setChorusMute;
        this.e = "DoubleChorusComponent";
        this.f = new CompositeDisposable();
    }

    @Override // X.InterfaceC20950116ro
    public final void LIZJ(String str, String interactID, boolean z, boolean z2, boolean z3, boolean z4) {
        String str2;
        Intrinsics.checkNotNullParameter(interactID, "interactID");
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.OJ0(interactID)) {
            str2 = "2";
        } else {
            str2 = ProfileManager.VERSION;
            if (z4 ? !z : z || !z3) {
                str2 = "0";
            }
        }
        InterfaceC20971716vI interfaceC20971716vILJJLIIIJ = C20900316jm.LJJLIIIJ(this);
        if (interfaceC20971716vILJJLIIIJ != null) {
            interfaceC20971716vILJJLIIIJ.LIZ("double_mute_status", str2);
        }
    }
}
