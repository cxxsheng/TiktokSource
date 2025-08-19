package com.bytedance.android.live.revlink.link.biz.component;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C17AR;
import X.C20864816e3;
import X.C20870816f1;
import X.C20894116im;
import X.C20900316jm;
import X.C20915316mC;
import X.C20936016pX;
import X.C20950816rv;
import X.C20964716uA;
import X.C20981216wp;
import X.InterfaceC20867216eR;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20906416kl;
import X.InterfaceC20907116ks;
import X.InterfaceC20964616u9;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiInteractIconComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final C20894116im b;
    public final String c;
    public final CompositeDisposable d;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.d.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return getContext();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        Function0 multiInteractIconComponent$attach$clickHandler$2;
        if (C20864816e3.LIZ()) {
            multiInteractIconComponent$attach$clickHandler$2 = new MultiInteractIconComponent$attach$clickHandler$1(this);
        } else {
            multiInteractIconComponent$attach$clickHandler$2 = new MultiInteractIconComponent$attach$clickHandler$2(this);
        }
        DisposableKt.bind(C17AR.LJFF(this.a.mj0().LIZ(), multiInteractIconComponent$attach$clickHandler$2), this.d);
    }

    public final void LIZ() {
        String str;
        String str2;
        boolean z;
        C20981216wp c20981216wpF9;
        PkBaseDataContext pkBaseDataContext = this.b.h.i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("channel_id", String.valueOf(this.a.getChannelID()));
        if (pkBaseDataContext.f6074Y instanceof C20915316mC) {
            str = "pve";
        } else if (!pkBaseDataContext.Ov0().LIZIZ()) {
            str = "npk";
        } else {
            str = "connection";
        }
        linkedHashMap.put("room_status", str);
        linkedHashMap.put("anchor_cnt", String.valueOf(((CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ).size()));
        linkedHashMap.put("anchor_connect_status", String.valueOf(((CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ).size()));
        linkedHashMap.put("pk_id", String.valueOf(pkBaseDataContext.Zk1()));
        linkedHashMap.putAll(C20900316jm.LJJLIIIIJ(this).LJI());
        LiveMode streamType = this.a.getRoom().getStreamType();
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        if (streamType == liveMode) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_game", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_interact_icon_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            if (this.a.getRoom().getStreamType() == liveMode) {
                this.a.mj0().LJIIIZ();
                return;
            }
            if (C20964716uA.LIZ(C20900316jm.LJJJJL(this))) {
                InterfaceC20964616u9 interfaceC20964616u9LJJJJL = C20900316jm.LJJJJL(this);
                if (interfaceC20964616u9LJJJJL != null && interfaceC20964616u9LJJJJL.be()) {
                    InterfaceC20906416kl interfaceC20906416klLJJJ = C20900316jm.LJJJ(this);
                    if (interfaceC20906416klLJJJ != null) {
                        interfaceC20906416klLJJJ.aa();
                        return;
                    }
                    return;
                }
                InterfaceC20964616u9 interfaceC20964616u9LJJJJL2 = C20900316jm.LJJJJL(this);
                if (interfaceC20964616u9LJJJJL2 != null && interfaceC20964616u9LJJJJL2.I6()) {
                    InterfaceC20964616u9 interfaceC20964616u9LJJJJL3 = C20900316jm.LJJJJL(this);
                    if (interfaceC20964616u9LJJJJL3 == null) {
                        return;
                    }
                    interfaceC20964616u9LJJJJL3.S2();
                    return;
                }
                InterfaceC20906416kl interfaceC20906416klLJJJ2 = C20900316jm.LJJJ(this);
                if (interfaceC20906416klLJJJ2 == null) {
                    return;
                }
                interfaceC20906416klLJJJ2.I1();
                return;
            }
            InterfaceC20964616u9 interfaceC20964616u9LJJJJL4 = C20900316jm.LJJJJL(this);
            if (interfaceC20964616u9LJJJJL4 != null && interfaceC20964616u9LJJJJL4.I6()) {
                InterfaceC20964616u9 interfaceC20964616u9LJJJJL5 = C20900316jm.LJJJJL(this);
                if (interfaceC20964616u9LJJJJL5 != null) {
                    interfaceC20964616u9LJJJJL5.S2();
                    return;
                }
                return;
            }
            Iterator<T> it = this.a.LJJLJLI().LJIIIIZZ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C20870816f1) next).LIZIZ, "team_pk_invite")) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
            if (!r6.isEmpty()) {
                if (z) {
                    InterfaceC20906416kl interfaceC20906416klLJJJ3 = C20900316jm.LJJJ(this);
                    if (interfaceC20906416klLJJJ3 != null) {
                        interfaceC20906416klLJJJ3.H7();
                        return;
                    }
                    return;
                }
                InterfaceC20906416kl interfaceC20906416klLJJJ4 = C20900316jm.LJJJ(this);
                if (interfaceC20906416klLJJJ4 == null) {
                    return;
                }
                interfaceC20906416klLJJJ4.I1();
                return;
            }
            InterfaceC20907116ks interfaceC20907116ksLJJIJIIJI = C20900316jm.LJJIJIIJI(this);
            if (interfaceC20907116ksLJJIJIIJI != null && (c20981216wpF9 = interfaceC20907116ksLJJIJIIJI.F9()) != null && (c20981216wpF9.LJIIIZ() instanceof C20950816rv)) {
                this.a.mj0().LJIIIIZZ();
                return;
            }
            InterfaceC20906416kl interfaceC20906416klLJJJ5 = C20900316jm.LJJJ(this);
            if (interfaceC20906416klLJJJ5 != null) {
                interfaceC20906416klLJJJ5.mf(0, -1);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public MultiInteractIconComponent(InterfaceC20900716jq context, C20894116im pkContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        this.a = context;
        this.b = pkContextHolder;
        this.c = "MultiInteractIconComponent";
        this.d = new CompositeDisposable();
    }
}
