package com.bytedance.android.live.revlink.impl.multianchor.presenter;

import X.AbstractC20869616ep;
import X.C0AW9;
import X.C0AWA;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1614380s0H;
import X.C20863616dr;
import X.C20871116f4;
import X.C20871216f5;
import X.C20872716fK;
import X.C20887516hi;
import X.C20902216k5;
import X.C20903816kL;
import X.C20936016pX;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1641590siA;
import X.InterfaceC20867216eR;
import X.InterfaceC20870916f2;
import X.InterfaceC20880116gW;
import X.InterfaceC20887716hk;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20941316qO;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiLinkAudienceControlPresenter extends AbstractC20869616ep<InterfaceC20870916f2> implements Observer<KVData> {
    public IRoom b;
    public final InterfaceC20941316qO c;
    public final InterfaceC20896516jA d;
    public final InterfaceC20901816k1 e;
    public final InterfaceC1641590siA f;
    public final CompositeDisposable g = new CompositeDisposable();
    public boolean h;

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(InterfaceC20870916f2 t2) {
        Observable observableI91;
        Disposable disposableSubscribe;
        NextLiveData<IRoom> nextLiveDataE21;
        Observable observableLIZ;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(t2, "t");
        this.a = t2;
        InterfaceC20896516jA interfaceC20896516jA = this.d;
        if (interfaceC20896516jA != null && (nextLiveDataE21 = interfaceC20896516jA.E21()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataE21)) != null && (disposableSubscribe2 = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 169), 352))) != null) {
            DisposableKt.bind(disposableSubscribe2, this.g);
        }
        InterfaceC1641590siA interfaceC1641590siA = this.f;
        if (interfaceC1641590siA != null && (observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null)) != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new MultiLinkAudienceControlPresenter$attach$2(this), 353))) != null) {
            DisposableKt.bind(disposableSubscribe, this.g);
        }
        LIZJ(false);
    }

    public final void LIZIZ(ILinkerMessage iLinkerMessage) {
        C20902216k5 c20902216k5A2;
        InterfaceC20901816k1 interfaceC20901816k1;
        MultiEnterRoomTracer multiEnterRoomTracerB0;
        C20903816kL c20903816kLN;
        List<IAnchorLinkUserBridge> linkUsers;
        C20902216k5 c20902216k5A22;
        InterfaceC20901816k1 interfaceC20901816k12 = this.e;
        Integer numValueOf = null;
        if (interfaceC20901816k12 != null) {
            c20902216k5A2 = interfaceC20901816k12.A2();
        } else {
            c20902216k5A2 = null;
        }
        if (c20902216k5A2 == null || !c20902216k5A2.LJ()) {
            C21223317um.LJ("ttlive_anchor_link", "audience loadMultiAnchorLinkWidget by enter message", null);
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.e;
        if ((interfaceC20901816k13 == null || (c20902216k5A22 = interfaceC20901816k13.A2()) == null || !c20902216k5A22.LJ()) && (interfaceC20901816k1 = this.e) != null && (multiEnterRoomTracerB0 = interfaceC20901816k1.B0()) != null) {
            multiEnterRoomTracerB0.LIZLLL(MultiEnterRoomTracer.MultiLoadSource.LinkerEnter);
        }
        InterfaceC20870916f2 interfaceC20870916f2 = (InterfaceC20870916f2) this.a;
        if (interfaceC20870916f2 != null) {
            C20871216f5 c20871216f5 = C20871216f5.LIZIZ;
            Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
            interfaceC20870916f2.I5(iLinkerMessage.getLinkerId(), c20871216f5, C20887516hi.LIZIZ(iLinkerMessage), null);
        }
        ILinkerEnterContentBridge enter = iLinkerMessage.getEnter();
        if (enter != null && (linkUsers = enter.getLinkUsers()) != null) {
            numValueOf = Integer.valueOf(linkUsers.size());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("connection_type", "anchor");
        linkedHashMap.put("anchor_connect_status", String.valueOf(numValueOf));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        InterfaceC20901816k1 interfaceC20901816k14 = this.e;
        if (interfaceC20901816k14 != null && (c20903816kLN = interfaceC20901816k14.N()) != null) {
            c20903816kLN.LJIIL(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_transform", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZJ(boolean z) {
        C0AWA c0awaLIZ;
        int iLIZJ;
        InterfaceC20901816k1 interfaceC20901816k1;
        MultiEnterRoomTracer multiEnterRoomTracerB0;
        C20872716fK c20872716fKLLJLL;
        InterfaceC20901816k1 interfaceC20901816k12;
        C20872716fK c20872716fKLLJLL2;
        IRoom iRoom = this.b;
        if (iRoom != null && (c0awaLIZ = C0AW9.LIZ(iRoom)) != null) {
            long j = c0awaLIZ.LIZ;
            InterfaceC20901816k1 interfaceC20901816k13 = this.e;
            InterfaceC20887716hk interfaceC20887716hkO = null;
            if (interfaceC20901816k13 != null) {
                interfaceC20887716hkO = interfaceC20901816k13.O();
            }
            if (interfaceC20887716hkO != null) {
                iLIZJ = interfaceC20887716hkO.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if ((!z || !C20863616dr.LIZ(iLIZJ, 64)) && (interfaceC20901816k1 = this.e) != null && (multiEnterRoomTracerB0 = interfaceC20901816k1.B0()) != null) {
                multiEnterRoomTracerB0.LIZLLL(MultiEnterRoomTracer.MultiLoadSource.RoomEnter);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMultiAudienceWidget, channelId=");
            sb.append(j);
            C21223317um.LIZLLL("ttlive_anchor_link", StringBuilderCache.release(sb));
            if (!this.h && (interfaceC20901816k12 = this.e) != null && (c20872716fKLLJLL2 = interfaceC20901816k12.LLJLL()) != null && c20872716fKLLJLL2.LIZ() && j > 0) {
                this.h = true;
                InterfaceC20941316qO interfaceC20941316qO = this.c;
                if (interfaceC20941316qO != null) {
                    interfaceC20941316qO.LJIIZILJ(7, 4, j, "enter_room_preload");
                }
            }
            InterfaceC20901816k1 interfaceC20901816k14 = this.e;
            if (interfaceC20901816k14 != null && (c20872716fKLLJLL = interfaceC20901816k14.LLJLL()) != null) {
                ((InterfaceC20880116gW) c20872716fKLLJLL.LIZIZ.getValue()).getDelayLoadLinkWidget();
            }
            InterfaceC20870916f2 interfaceC20870916f2 = (InterfaceC20870916f2) this.a;
            if (interfaceC20870916f2 != null) {
                interfaceC20870916f2.I5(j, C20871116f4.LIZIZ, null, null);
            }
        }
    }

    public MultiLinkAudienceControlPresenter(IRoom iRoom, InterfaceC20941316qO interfaceC20941316qO, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA) {
        this.b = iRoom;
        this.c = interfaceC20941316qO;
        this.d = interfaceC20896516jA;
        this.e = interfaceC20901816k1;
        this.f = interfaceC1641590siA;
    }
}
