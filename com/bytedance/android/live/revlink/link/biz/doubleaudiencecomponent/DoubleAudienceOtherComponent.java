package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.AbstractC20930516oe;
import X.AnonymousClass1703;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C17AR;
import X.C20523015Cf;
import X.C20866416eJ;
import X.C20866516eK;
import X.C20875416fl;
import X.C20882916gy;
import X.C20883716h6;
import X.C20883816h7;
import X.C20883916h8;
import X.C20884316hC;
import X.C20900316jm;
import X.C20903316kG;
import X.C20903816kL;
import X.C20930916oi;
import X.C20936016pX;
import X.C20953416sL;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1530005s7;
import X.InterfaceC20867216eR;
import X.InterfaceC20882216gr;
import X.InterfaceC20883516h4;
import X.InterfaceC20884116hA;
import X.InterfaceC20887716hk;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20912116lg;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleAudienceOtherComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final C20882916gy b;
    public final CompositeDisposable c;
    public long d;
    public final String e;
    public long f;
    public long g;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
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
    public final void LIZIZ() {
        Disposable disposableSubscribe;
        C20903316kG c20903316kGLLLIIII;
        C20875416fl c20875416flLJIILL = C20900316jm.LJIILL(this);
        if (c20875416flLJIILL.LIZIZ) {
            c20875416flLJIILL.LIZJ = c20875416flLJIILL.LJ;
            c20875416flLJIILL.LJ = 0L;
        } else {
            c20875416flLJIILL.LIZJ = System.currentTimeMillis();
            c20875416flLJIILL.LJI = 0L;
        }
        c20875416flLJIILL.LJFF = 2;
        Intrinsics.checkNotNullParameter(this, "<this>");
        C20866516eK c20866516eKK1 = this.a.k1();
        c20866516eKK1.getClass();
        System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k1 = c20866516eKK1.LIZ;
        C20903816kL c20903816kLN = null;
        if (interfaceC20901816k1 != null) {
            c20903816kLN = interfaceC20901816k1.N();
        }
        InterfaceC20901816k1 interfaceC20901816k12 = c20866516eKK1.LIZ;
        if (interfaceC20901816k12 != null && (c20903316kGLLLIIII = interfaceC20901816k12.LLLIIII()) != null) {
            c20903316kGLLLIIII.LIZ();
        }
        if (c20903816kLN != null) {
            c20903816kLN.LJIIIIZZ();
        }
        C20883716h6 c20883716h6 = C20900316jm.LJJLIIIJJI(this).LIZJ;
        if (c20883716h6 != null) {
            c20883716h6.LIZIZ();
        }
        this.d = System.currentTimeMillis();
        this.a.LLJJIJIL().Wr(false);
        C20884316hC.LIZJ("pk");
        this.a.LLJJIJIL().Ts("7");
        AnonymousClass1703 anonymousClass1703 = AnonymousClass1703.LIZ;
        anonymousClass1703.getClass();
        InterfaceC20884116hA interfaceC20884116hA = (InterfaceC20884116hA) AnonymousClass1703.LJII.getValue(anonymousClass1703, AnonymousClass1703.LIZIZ[5]);
        Intrinsics.checkNotNullParameter(interfaceC20884116hA, "<this>");
        if (interfaceC20884116hA.getTotalSwitch() && interfaceC20884116hA.getSmoothClose()) {
            DisposableKt.bind(C17AR.LJII(this.a.y().D8(), new DoubleAudienceOtherComponent$attach$1(this)), this.c);
        }
        Observable<Integer> observableKw = ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).Kw();
        if (observableKw != null && (disposableSubscribe = observableKw.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 332), 629))) != null) {
            DisposableKt.bind(disposableSubscribe, this.c);
        }
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI != null && interfaceC20887716hkLJJIFFI.ka()) {
            this.f = System.currentTimeMillis();
        }
        this.a.gd(new DoubleAudienceOtherComponent$attach$3(this), new DoubleAudienceOtherComponent$attach$4(this));
        C20883816h7.LIZ();
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        C20883916h8 c20883916h8;
        InterfaceC20912116lg interfaceC20912116lg;
        MutableLiveData mutableLiveDataRy0;
        long j;
        String strG81;
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        LiveData<String> battleEffectInfo;
        MutableLiveData mutableLiveDataIa0;
        MutableLiveData mutableLiveDataR3;
        LiveData<AbstractC20930516oe> liveDataN61;
        C21223317um.LJ(C20523015Cf.LIZ(this), "LinkCrossRoomAudienceWidget onDestroy", null);
        Disposable disposable = this.b.LIZIZ.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        C20883716h6 c20883716h6 = C20900316jm.LJJLIIIJJI(this).LIZJ;
        if (c20883716h6 != null) {
            InterfaceC20912116lg interfaceC20912116lgLIZ = c20883716h6.LIZ();
            if (interfaceC20912116lgLIZ != null && (liveDataN61 = interfaceC20912116lgLIZ.n61()) != null) {
                liveDataN61.removeObserver(c20883716h6.f);
            }
            InterfaceC20905916kg interfaceC20905916kgLJII = c20883716h6.a.h().LJII();
            if (interfaceC20905916kgLJII != null && (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) != null) {
                mutableLiveDataR3.removeObserver(c20883716h6.g);
            }
            InterfaceC20912116lg interfaceC20912116lgLIZ2 = c20883716h6.LIZ();
            if (interfaceC20912116lgLIZ2 != null && (mutableLiveDataIa0 = interfaceC20912116lgLIZ2.Ia0()) != null) {
                mutableLiveDataIa0.removeObserver(c20883716h6.h);
            }
            InterfaceC20912116lg interfaceC20912116lgLIZ3 = c20883716h6.LIZ();
            if (interfaceC20912116lgLIZ3 != null && (battleEffectInfo = interfaceC20912116lgLIZ3.getBattleEffectInfo()) != null) {
                battleEffectInfo.removeObserver(c20883716h6.i);
            }
            c20883716h6.b.postValue(C20930916oi.LIZIZ);
            c20883716h6.c.postValue(null);
        }
        this.c.clear();
        if (!C20900316jm.LJIILL(this).LIZLLL) {
            if (this.f > 0) {
                this.g += System.currentTimeMillis() - this.f;
                this.f = 0L;
            }
            long j2 = this.g;
            if (C20900316jm.LJIILL(this).LIZJ > 0) {
                j = C20900316jm.LJIILL(this).LIZJ;
            } else {
                j = this.d;
            }
            if (j != 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                if (jCurrentTimeMillis > j2) {
                    jCurrentTimeMillis -= j2;
                }
                if (jCurrentTimeMillis > C20900316jm.LJIILL(this).LJI) {
                    jCurrentTimeMillis -= C20900316jm.LJIILL(this).LJI;
                }
                if (jCurrentTimeMillis < 1000) {
                    linkedHashMap.put("watch_connection_duration", String.valueOf(jCurrentTimeMillis / 1000.0f));
                } else {
                    linkedHashMap.put("watch_connection_duration", String.valueOf(jCurrentTimeMillis / 1000));
                }
                linkedHashMap.put("connection_type", "anchor");
                linkedHashMap.put("anchor_cnt", "2");
                linkedHashMap.put("anchor_connect_status", "2");
                linkedHashMap.put("linkmic_scene", ProfileManager.VERSION);
                C20900316jm.LJJJIL(this).LJIIIZ(linkedHashMap);
                linkedHashMap.put("user_id", String.valueOf(C20900316jm.LJJLIIIJLJLI(this).LJ()));
                linkedHashMap.put("channel_id", String.valueOf(this.a.getChannelID()));
                InterfaceC20900516jo interfaceC20900516jo = this.a;
                if (interfaceC20900516jo == null || (interfaceC20882216grLLLLLLLLL = interfaceC20900516jo.LLLLLLLLL()) == null || (strG81 = interfaceC20882216grLLLLLLLLL.G81()) == null) {
                    strG81 = "";
                }
                linkedHashMap.put("live_source", strG81);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                C20900316jm.LJIJJ(this).LJIIL(c20936016pX);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_watch_duration", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
        }
        C20875416fl c20875416flLJIILL = C20900316jm.LJIILL(this);
        boolean z = C20900316jm.LJIILL(this).LIZLLL;
        long j3 = this.g;
        if (!z) {
            c20875416flLJIILL.LIZJ = 0L;
            c20875416flLJIILL.LJI = 0L;
        } else {
            c20875416flLJIILL.LJI += j3;
        }
        c20875416flLJIILL.LIZIZ = false;
        this.a.LLJJIJIL().Wr(true);
        this.a.LLJJIJIL().WA0();
        this.a.y().Ar().setValue("");
        this.a.y().qK0().setValue(Boolean.FALSE);
        this.a.LLJJIJIL().E51(false);
        C20953416sL c20953416sLLJJLJ = C20900316jm.LJJLJ(this);
        if (c20953416sLLJJLJ != null) {
            c20953416sLLJJLJ.fl1();
        }
        IPkAudienceLoadService iPkAudienceLoadServiceW2 = this.a.w2();
        if (iPkAudienceLoadServiceW2 != null) {
            iPkAudienceLoadServiceW2.reset();
        }
        C20884316hC.LIZJ("default");
        ScopeManager.LIZ.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(ScopeManager.LJ, RevenueInstanceScope.class);
        if (interfaceC1530005s7LIZJ != null && (c20883916h8 = (C20883916h8) ScopeManager.LJFF(interfaceC1530005s7LIZJ, C20883916h8.class)) != null && (interfaceC20912116lg = c20883916h8.c) != null && (mutableLiveDataRy0 = interfaceC20912116lg.ry0()) != null) {
            mutableLiveDataRy0.removeObserver(c20883916h8.g);
        }
    }

    public final void onEvent(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 30) {
                C20900316jm.LJIJJLI(this).getClass();
                C20866416eJ.LIZ("background");
                this.a.ji().setStatus(this.a.LLZLL(), false);
            } else {
                if (num.intValue() != 31) {
                    return;
                }
                C20900316jm.LJIJJLI(this).getClass();
                C20866416eJ.LIZ("suspend");
                this.a.ji().setStatus(this.a.LLZLL(), true);
            }
        }
    }

    public DoubleAudienceOtherComponent(InterfaceC20900516jo context, C20882916gy bizDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = bizDataContext;
        this.c = new CompositeDisposable();
        this.e = "DoubleAudienceOtherComponent";
    }
}
