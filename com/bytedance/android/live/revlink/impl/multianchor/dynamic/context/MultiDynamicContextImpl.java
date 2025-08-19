package com.bytedance.android.live.revlink.impl.multianchor.dynamic.context;

import X.AbstractC20930516oe;
import X.AnonymousClass1700;
import X.C0PO8;
import X.C0ZSE;
import X.C1614380s0H;
import X.C1627510sLS;
import X.C1639270seQ;
import X.C171S;
import X.C172S;
import X.C17AR;
import X.C17G4;
import X.C17PT;
import X.C183P;
import X.C20875616fn;
import X.C20876216ft;
import X.C20880916ge;
import X.C20903816kL;
import X.C20964416u7;
import X.C20970916vA;
import X.C20971016vB;
import X.C20971816vJ;
import X.C20974316vi;
import X.C20974516vk;
import X.C21223317um;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC1702506eq;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import X.InterfaceC20944616qv;
import X.InterfaceC20951616s3;
import X.InterfaceC20971716vI;
import X.InterfaceC20971916vK;
import X.InterfaceC20974216vh;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS320S0100000_29;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MultiDynamicContextImpl implements C172S, InterfaceC20971716vI {
    public final Function0<Integer> a;
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;
    public final InterfaceC20912116lg e;
    public final InterfaceC20971916vK f;
    public final InterfaceC20944616qv g;
    public final InterfaceC20974216vh h;
    public final InterfaceC20901816k1 i;
    public final CompositeDisposable j;
    public final boolean k;
    public InterfaceC20971716vI l;

    /* renamed from: m, reason: collision with root package name */
    public final C20974316vi f6095m;
    public final C20876216ft n;
    public final Lazy o;
    public final C20971016vB p;
    public final C20970916vA q;

    public MultiDynamicContextImpl() {
        throw null;
    }

    @Override // X.InterfaceC20971716vI
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20971716vI
    public final void LJI() {
    }

    @Override // X.InterfaceC20971716vI
    public final String LJIIJ(List<String> list) {
        return "";
    }

    public final void LJIILIIL() {
        Boolean boolValueOf;
        boolean zBooleanValue;
        int iHashCode;
        List<IAnchorLinkUser> listEmptyList;
        Boolean boolValueOf2;
        String strLIZ;
        List<IAnchorLinkUser> listEmptyList2;
        NextLiveData<Boolean> nextLiveDataZN0;
        Disposable disposableLJIIIIZZ;
        NextLiveData<Boolean> nextLiveDataIF0;
        Disposable disposableLJIIIIZZ2;
        C20903816kL c20903816kLN;
        Disposable disposableLJ;
        LiveData<AbstractC20930516oe> liveDataN61;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20880916ge c20880916geLLLLZLL;
        C17PT c17pt;
        IBaseUser currentUser;
        C17G4 roomContext;
        IBaseUserBase iBaseUserBaseSS;
        InterfaceC20912116lg interfaceC20912116lg;
        LiveData<AbstractC20930516oe> liveDataN612;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl1;
        Disposable disposableLIZ2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLa;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLa2;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<C20971816vJ> interfaceC1162704ZyCd;
        Disposable disposableLIZIZ;
        NextLiveData<Integer> cleanMode;
        Observable observableLIZ;
        Disposable disposableSubscribe2;
        NextLiveData<Boolean> nextLiveDataZN02;
        Disposable disposableLJIIIIZZ3;
        NextLiveData<Boolean> nextLiveDataIF02;
        Disposable disposableLJIIIIZZ4;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Disposable disposableLJ2;
        C20875616fn c20875616fnI2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl12;
        Disposable disposableLIZ3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLa3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLa4;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLa5;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe3;
        InterfaceC1162704Zy<C20971816vJ> interfaceC1162704ZyCd2;
        Disposable disposableLIZIZ2;
        NextLiveData<Integer> cleanMode2;
        Observable observableLIZ2;
        Disposable disposableSubscribe4;
        C20971016vB c20971016vB = this.p;
        InterfaceC20896516jA interfaceC20896516jA = c20971016vB.b;
        if (interfaceC20896516jA != null && (cleanMode2 = interfaceC20896516jA.getCleanMode()) != null && (observableLIZ2 = C1614380s0H.LIZ(cleanMode2)) != null && (disposableSubscribe4 = observableLIZ2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20971016vB, 447), 791))) != null) {
            DisposableKt.bind(disposableSubscribe4, c20971016vB.f4339m);
        }
        InterfaceC20971916vK interfaceC20971916vK = c20971016vB.f;
        if (interfaceC20971916vK != null && (interfaceC1162704ZyCd2 = interfaceC20971916vK.cd()) != null && (disposableLIZIZ2 = C0ZSE.LIZIZ(interfaceC1162704ZyCd2, new AObjectS332S0100000_43(c20971016vB, 449))) != null) {
            DisposableKt.bind(disposableLIZIZ2, c20971016vB.f4339m);
        }
        InterfaceC20951616s3 interfaceC20951616s3 = c20971016vB.j;
        if (interfaceC20951616s3 != null) {
            interfaceC20951616s3.LJIIIIZZ(c20971016vB.F);
        }
        InterfaceC20971916vK interfaceC20971916vK2 = c20971016vB.f;
        if (interfaceC20971916vK2 != null && (interfaceC1162204ZtLa5 = interfaceC20971916vK2.La()) != null && (observableOnValueChanged2 = interfaceC1162204ZtLa5.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20971016vB, 450), 794))) != null) {
            DisposableKt.bind(disposableSubscribe3, c20971016vB.f4339m);
        }
        MutableLiveData<Boolean> mutableLiveData3 = c20971016vB.q;
        InterfaceC20971916vK interfaceC20971916vK3 = c20971016vB.f;
        if (interfaceC20971916vK3 != null && (interfaceC1162204ZtLa4 = interfaceC20971916vK3.La()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC1162204ZtLa4.getValue().booleanValue());
        } else {
            boolValueOf = Boolean.TRUE;
        }
        mutableLiveData3.setValue(boolValueOf);
        MutableLiveData<JSONObject> mutableLiveData4 = c20971016vB.G;
        InterfaceC20971916vK interfaceC20971916vK4 = c20971016vB.f;
        if (interfaceC20971916vK4 != null && (interfaceC1162204ZtLa3 = interfaceC20971916vK4.La()) != null) {
            zBooleanValue = interfaceC1162204ZtLa3.getValue().booleanValue();
        } else {
            zBooleanValue = true;
        }
        mutableLiveData4.setValue(C20971016vB.LJ(zBooleanValue));
        InterfaceC20901816k1 interfaceC20901816k12 = c20971016vB.d;
        String string = null;
        if (interfaceC20901816k12 != null && (c20875616fnI2 = interfaceC20901816k12.i2()) != null && (interfaceC1162204ZtDl12 = c20875616fnI2.dl1()) != null && (disposableLIZ3 = C0ZSE.LIZ(interfaceC1162204ZtDl12, new AObjectS320S0100000_29(c20971016vB, 13))) != null) {
            DisposableKt.bind(disposableLIZ3, c20971016vB.f4339m);
        }
        DisposableKt.bind(C17AR.LJ(c20971016vB.e.V00(), true, new RevLinkOldDynamicDataContext$attach$5(c20971016vB)), c20971016vB.f4339m);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach anchorLinkUserCenter: ");
        sb.append(c20971016vB.g);
        C21223317um.LIZJ(4, "MultiDynamicContextImpl", StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("attach with anchorLinkUserCenter: ");
        InterfaceC20944616qv interfaceC20944616qv = c20971016vB.g;
        if (interfaceC20944616qv != null) {
            iHashCode = interfaceC20944616qv.hashCode();
        } else {
            iHashCode = 0;
        }
        sb2.append(iHashCode);
        C21223317um.LIZJ(4, "multi_lynx_user", StringBuilderCache.release(sb2), null);
        InterfaceC20944616qv interfaceC20944616qv2 = c20971016vB.g;
        if (interfaceC20944616qv2 != null && (disposableLJ2 = interfaceC20944616qv2.LJ(new RevLinkOldDynamicDataContext$attach$6(c20971016vB))) != null) {
            DisposableKt.bind(disposableLJ2, c20971016vB.f4339m);
        }
        InterfaceC20944616qv interfaceC20944616qv3 = c20971016vB.g;
        if (interfaceC20944616qv3 == null || (listEmptyList = interfaceC20944616qv3.getOnlineUserList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c20971016vB.a.invoke().intValue();
        c20971016vB.v.setValue(listEmptyList);
        PkAnchorLauncher pkAnchorLauncherZk1 = c20971016vB.e.zk1();
        if (pkAnchorLauncherZk1 != null && (mutableLiveData2 = pkAnchorLauncherZk1.LJIJ) != null) {
            mutableLiveData2.observeForever(c20971016vB.A);
        }
        PkAnchorLauncher pkAnchorLauncherZk12 = c20971016vB.e.zk1();
        if (pkAnchorLauncherZk12 != null && (mutableLiveData = pkAnchorLauncherZk12.LJIJJ) != null) {
            mutableLiveData.observeForever(c20971016vB.B);
        }
        c20971016vB.e.v20().observeForever(c20971016vB.C);
        InterfaceC20896516jA interfaceC20896516jA2 = c20971016vB.b;
        if (interfaceC20896516jA2 != null && (nextLiveDataIF02 = interfaceC20896516jA2.IF0()) != null && (disposableLJIIIIZZ4 = C17AR.LJIIIIZZ(nextLiveDataIF02, new AObjectS332S0100000_43(c20971016vB, 455))) != null) {
            DisposableKt.bind(disposableLJIIIIZZ4, c20971016vB.f4339m);
        }
        InterfaceC20896516jA interfaceC20896516jA3 = c20971016vB.b;
        if (interfaceC20896516jA3 != null && (nextLiveDataZN02 = interfaceC20896516jA3.zN0()) != null && (disposableLJIIIIZZ3 = C17AR.LJIIIIZZ(nextLiveDataZN02, new AObjectS332S0100000_43(c20971016vB, 456))) != null) {
            DisposableKt.bind(disposableLJIIIIZZ3, c20971016vB.f4339m);
        }
        C20970916vA c20970916vA = this.q;
        c20970916vA.getClass();
        if (AnonymousClass1700.LIZ.LJI()) {
            InterfaceC20896516jA interfaceC20896516jA4 = c20970916vA.b;
            if (interfaceC20896516jA4 != null && (cleanMode = interfaceC20896516jA4.getCleanMode()) != null && (observableLIZ = C1614380s0H.LIZ(cleanMode)) != null && (disposableSubscribe2 = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20970916vA, 465), 789))) != null) {
                DisposableKt.bind(disposableSubscribe2, c20970916vA.o);
            }
            InterfaceC20971916vK interfaceC20971916vK5 = c20970916vA.f;
            if (interfaceC20971916vK5 != null && (interfaceC1162704ZyCd = interfaceC20971916vK5.cd()) != null && (disposableLIZIZ = C0ZSE.LIZIZ(interfaceC1162704ZyCd, new AObjectS332S0100000_43(c20970916vA, 445))) != null) {
                DisposableKt.bind(disposableLIZIZ, c20970916vA.o);
            }
            MutableLiveData<Boolean> mutableLiveData5 = c20970916vA.B;
            if (mutableLiveData5 != null) {
                mutableLiveData5.observeForever(c20970916vA.C);
            }
            InterfaceC20971916vK interfaceC20971916vK6 = c20970916vA.f;
            if (interfaceC20971916vK6 != null && (interfaceC1162204ZtLa2 = interfaceC20971916vK6.La()) != null && (observableOnValueChanged = interfaceC1162204ZtLa2.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20970916vA, 446), 790))) != null) {
                DisposableKt.bind(disposableSubscribe, c20970916vA.o);
            }
            MutableLiveData<Boolean> mutableLiveData6 = c20970916vA.B;
            InterfaceC20971916vK interfaceC20971916vK7 = c20970916vA.f;
            if (interfaceC20971916vK7 != null && (interfaceC1162204ZtLa = interfaceC20971916vK7.La()) != null) {
                boolValueOf2 = Boolean.valueOf(interfaceC1162204ZtLa.getValue().booleanValue());
            } else {
                boolValueOf2 = Boolean.TRUE;
            }
            mutableLiveData6.setValue(boolValueOf2);
            C20875616fn c20875616fnLIZIZ = c20970916vA.LIZIZ();
            if (c20875616fnLIZIZ != null && (interfaceC1162204ZtDl1 = c20875616fnLIZIZ.dl1()) != null && (disposableLIZ2 = C0ZSE.LIZ(interfaceC1162204ZtDl1, new AObjectS320S0100000_29(c20970916vA, 11))) != null) {
                DisposableKt.bind(disposableLIZ2, c20970916vA.o);
            }
            C20875616fn c20875616fnLIZIZ2 = c20970916vA.LIZIZ();
            if (c20875616fnLIZIZ2 != null && (interfaceC1162204ZtCl1 = c20875616fnLIZIZ2.cl1()) != null && (disposableLIZ = C0ZSE.LIZ(interfaceC1162204ZtCl1, new AObjectS320S0100000_29(c20970916vA, 12))) != null) {
                DisposableKt.bind(disposableLIZ, c20970916vA.o);
            }
            InterfaceC20951616s3 interfaceC20951616s32 = c20970916vA.i;
            if (interfaceC20951616s32 != null) {
                interfaceC20951616s32.LJIIIIZZ(c20970916vA.F);
            }
            C20875616fn c20875616fnLIZIZ3 = c20970916vA.LIZIZ();
            if (c20875616fnLIZIZ3 != null && (interfaceC20912116lg = c20970916vA.e) != null && (liveDataN612 = interfaceC20912116lg.n61()) != null) {
                C20964416u7.LJII(liveDataN612, c20875616fnLIZIZ3.h);
            }
            DisposableKt.bind(C17AR.LJ(c20970916vA.e.V00(), true, new RevLinkDynamicDataContext$attach$6(c20970916vA)), c20970916vA.o);
            c20970916vA.e.v20().observeForever(c20970916vA.D);
            LiveData<AbstractC20930516oe> liveDataN613 = c20970916vA.e.n61();
            if (liveDataN613 != null) {
                liveDataN613.observeForever(c20970916vA.G);
            }
            String strLIZ2 = c20970916vA.LIZ();
            InterfaceC1487320ohL interfaceC1487320ohL = c20970916vA.c;
            String str = "";
            if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (iBaseUserBaseSS = roomContext.SS()) == null || (strLIZ = iBaseUserBaseSS.getIdString()) == null) {
                strLIZ = "";
            }
            if (strLIZ.length() != 0 || ((interfaceC20901816k1 = c20970916vA.k) != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null && (c17pt = c20880916geLLLLZLL.LIZIZ) != null && (currentUser = c17pt.getCurrentUser()) != null && (strLIZ = C1639270seQ.LIZ(currentUser)) != null && strLIZ.length() != 0)) {
                str = strLIZ;
            }
            if (Intrinsics.areEqual(strLIZ2, str) && ((liveDataN61 = c20970916vA.e.n61()) == null || liveDataN61.getValue() == null)) {
                c20970916vA.w.setValue(Integer.valueOf(RevPkState.FINISHED.ordinal()));
            }
            InterfaceC20944616qv interfaceC20944616qv4 = c20970916vA.g;
            if (interfaceC20944616qv4 != null && (disposableLJ = interfaceC20944616qv4.LJ(new RevLinkDynamicDataContext$attach$7(c20970916vA))) != null) {
                DisposableKt.bind(disposableLJ, c20970916vA.o);
            }
            InterfaceC20944616qv interfaceC20944616qv5 = c20970916vA.g;
            if (interfaceC20944616qv5 == null || (listEmptyList2 = interfaceC20944616qv5.getOnlineUserList()) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            c20970916vA.a.invoke().intValue();
            c20970916vA.A.setValue(listEmptyList2);
            InterfaceC20944616qv interfaceC20944616qv6 = c20970916vA.g;
            if (interfaceC20944616qv6 != null) {
                interfaceC20944616qv6.LJIJ(c20970916vA.E);
            }
            MutableLiveData<String> mutableLiveData7 = c20970916vA.f4336m;
            InterfaceC20901816k1 interfaceC20901816k13 = c20970916vA.d;
            if (interfaceC20901816k13 != null && (c20903816kLN = interfaceC20901816k13.N()) != null) {
                string = Long.valueOf(c20903816kLN.LIZJ()).toString();
            }
            mutableLiveData7.setValue(string);
            InterfaceC20896516jA interfaceC20896516jA5 = c20970916vA.b;
            if (interfaceC20896516jA5 != null && (nextLiveDataIF0 = interfaceC20896516jA5.IF0()) != null && (disposableLJIIIIZZ2 = C17AR.LJIIIIZZ(nextLiveDataIF0, new AObjectS332S0100000_43(c20970916vA, 452))) != null) {
                DisposableKt.bind(disposableLJIIIIZZ2, c20970916vA.o);
            }
            InterfaceC20896516jA interfaceC20896516jA6 = c20970916vA.b;
            if (interfaceC20896516jA6 != null && (nextLiveDataZN0 = interfaceC20896516jA6.zN0()) != null && (disposableLJIIIIZZ = C17AR.LJIIIIZZ(nextLiveDataZN0, new AObjectS332S0100000_43(c20970916vA, 454))) != null) {
                DisposableKt.bind(disposableLJIIIIZZ, c20970916vA.o);
            }
        }
        Pair pairLIZ = C183P.LIZ(MultiDynamicContextImpl$attach$1.INSTANCE);
        C0PO8 c0po8 = (C0PO8) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0po8.b.LIZ(c0po8, C0PO8.c[0])).LIZLLL(this);
        C20974516vk.LIZ((C1627510sLS) pairLIZ.getFirst(), "IPkLynxContainerService", this.d);
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.j);
        Pair pairLIZ2 = C183P.LIZ(new AObjectS521S0100000_43(this, 223));
        C20876216ft c20876216ft = (C20876216ft) pairLIZ2.getFirst();
        C951570alE c951570alE = c20876216ft.b;
        KProperty<?>[] kPropertyArr = C20876216ft.d;
        ((InterfaceC1702506eq) c951570alE.LIZ(c20876216ft, kPropertyArr[0])).LIZLLL(this.f6095m);
        C20876216ft c20876216ft2 = (C20876216ft) pairLIZ2.getFirst();
        ((InterfaceC1702506eq) c20876216ft2.c.LIZ(c20876216ft2, kPropertyArr[1])).LIZLLL(this);
        C20974516vk.LIZ((C1627510sLS) pairLIZ2.getFirst(), Reflection.getOrCreateKotlinClass(C20876216ft.class), this.d);
        DisposableKt.bind((Disposable) pairLIZ2.getSecond(), this.j);
        this.f6095m.getClass();
    }

    @Override // X.InterfaceC20971716vI
    public final void LIZLLL(List<String> list) {
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            interfaceC20971716vI.LIZLLL(list);
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJ(List<String> list) {
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            interfaceC20971716vI.LJ(list);
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIIIZZ(List<String> list) {
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            interfaceC20971716vI.LJIIIIZZ(list);
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIL(List<String> list) {
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            interfaceC20971716vI.LJIIL(list);
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LJII(CallContext callContext) {
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            interfaceC20971716vI.LJII(callContext);
        }
    }

    @Override // X.InterfaceC20971716vI
    public final int LJIIIZ(C171S params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            return interfaceC20971716vI.LJIIIZ(params);
        }
        return 1;
    }

    @Override // X.InterfaceC20971716vI
    public final JSONObject LIZJ(List<String> list) throws JSONException {
        C20971016vB c20971016vB = this.p;
        c20971016vB.getClass();
        JSONObject jSONObject = new JSONObject();
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                jSONObject.put(str, c20971016vB.gd(str));
            }
        }
        return jSONObject;
    }

    @Override // X.C172S
    public final void LJFF(int i) {
        InterfaceC20974216vh interfaceC20974216vh;
        if (this.k) {
            InterfaceC20974216vh interfaceC20974216vh2 = this.h;
            if (interfaceC20974216vh2 != null) {
                interfaceC20974216vh2.Kd();
                return;
            }
            return;
        }
        if (((Boolean) this.o.getValue()).booleanValue() || (interfaceC20974216vh = this.h) == null) {
            return;
        }
        interfaceC20974216vh.Kd();
    }

    @Override // X.InterfaceC20971716vI
    public final void LJIIJJI(CallContext context, List<String> tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tags, "tags");
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            interfaceC20971716vI.LJIIJJI(context, tags);
        }
    }

    @Override // X.InterfaceC20971716vI
    public final void LIZ(String event, String action) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(action, "action");
        if (AnonymousClass1700.LIZ.LJI()) {
            C20970916vA c20970916vA = this.q;
            c20970916vA.getClass();
            if (Intrinsics.areEqual(event, "intercom_data")) {
                c20970916vA.v.setValue(new JSONObject(action));
                return;
            } else {
                if (!Intrinsics.areEqual(event, "double_mute_status")) {
                    return;
                }
                c20970916vA.u.setValue(action);
                return;
            }
        }
        InterfaceC20971716vI interfaceC20971716vI = this.l;
        if (interfaceC20971716vI != null) {
            interfaceC20971716vI.LIZ(event, action);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiDynamicContextImpl(kotlin.jvm.functions.Function0 r15, X.InterfaceC20896516jA r16, X.InterfaceC1487320ohL r17, X.InterfaceC20901816k1 r18, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r19, X.C20893616ih r20, com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2 r21, X.C20893616ih r22, X.C20973216vX r23, X.InterfaceC20951616s3 r24, java.lang.String r25, int r26) {
        /*
            r14 = this;
            r2 = r26
            r12 = r25
            r11 = r24
            r0 = r2 & 512(0x200, float:7.175E-43)
            r1 = 0
            if (r0 == 0) goto Lc
            r11 = r1
        Lc:
            r0 = r2 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L11
            r12 = r1
        L11:
            r13 = 0
            java.lang.String r0 = "scene"
            r2 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "pkBaseDataContext"
            r6 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "seiDependencies"
            r10 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r14.<init>()
            r14.a = r2
            r3 = r16
            r14.b = r3
            r4 = r17
            r14.c = r4
            r5 = r18
            r14.d = r5
            r14.e = r6
            r7 = r20
            r14.f = r7
            r8 = r21
            r14.g = r8
            r9 = r22
            r14.h = r9
            r14.i = r1
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r14.j = r0
            X.17G4 r0 = r4.getRoomContext()
            if (r0 == 0) goto L8c
            boolean r1 = r0.Qv()
            r0 = 1
            if (r1 != r0) goto L8c
        L5b:
            r14.k = r0
            X.16vi r1 = new X.16vi
            com.bytedance.android.live.revlink.impl.multianchor.dynamic.context.MultiDynamicContextImpl$localComponentManager$1 r0 = new com.bytedance.android.live.revlink.impl.multianchor.dynamic.context.MultiDynamicContextImpl$localComponentManager$1
            r0.<init>(r14)
            r1.<init>(r0)
            r14.f6095m = r1
            X.16ft r0 = new X.16ft
            r0.<init>()
            r14.n = r0
            Y.AObjectS46S0000000_43 r1 = new Y.AObjectS46S0000000_43
            r0 = 349(0x15d, float:4.89E-43)
            r1.<init>(r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r14.o = r0
            X.16vB r1 = new X.16vB
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.p = r1
            X.16vA r1 = new X.16vA
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.q = r1
            return
        L8c:
            r0 = 0
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dynamic.context.MultiDynamicContextImpl.<init>(kotlin.jvm.functions.Function0, X.16jA, X.0ohL, X.16k1, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext, X.16ih, com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2, X.16ih, X.16vX, X.16s3, java.lang.String, int):void");
    }
}
