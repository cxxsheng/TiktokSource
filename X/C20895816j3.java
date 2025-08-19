package X;

import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseScoreDataContext$1;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16j3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20895816j3 extends C1627510sLS {
    public final LiveData<AbstractC20896216j7> b;
    public final MutableLiveData<List<C20896316j8>> c;
    public final InterfaceC20896516jA d;
    public final InterfaceC20901816k1 e;
    public final InterfaceC1641590siA f;
    public final NextLiveData<List<C20896316j8>> g;
    public final NextLiveData h;
    public final NextLiveData<C20965616uJ> i;
    public final NextLiveData j;
    public final MutableLiveData<C20965616uJ> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f4305m;
    public int n;
    public final HashMap<String, Long> o;
    public final C20895916j4 p;
    public final CompositeDisposable q;
    public final AObjectS180S0100000_43 r;

    public final void cl1() {
        if (this.n == 0) {
            this.l.setValue(Boolean.TRUE);
        }
        this.n++;
    }

    public final void bl1() {
        NextLiveData<Boolean> nextLiveDataR60;
        NextLiveData<Boolean> nextLiveDataIsHugeRewardPk;
        NextLiveData<Boolean> nextLiveDataXN;
        this.g.setValue(new ArrayList());
        this.i.setValue(null);
        this.k.setValue(null);
        this.o.clear();
        InterfaceC20896516jA interfaceC20896516jA = this.d;
        if (interfaceC20896516jA != null && (nextLiveDataXN = interfaceC20896516jA.XN()) != null) {
            nextLiveDataXN.setValue(Boolean.FALSE);
        }
        InterfaceC20896516jA interfaceC20896516jA2 = this.d;
        if (interfaceC20896516jA2 != null && (nextLiveDataIsHugeRewardPk = interfaceC20896516jA2.isHugeRewardPk()) != null) {
            nextLiveDataIsHugeRewardPk.setValue(Boolean.FALSE);
        }
        InterfaceC20896516jA interfaceC20896516jA3 = this.d;
        if (interfaceC20896516jA3 != null && (nextLiveDataR60 = interfaceC20896516jA3.R60()) != null) {
            nextLiveDataR60.setValue(Boolean.FALSE);
        }
    }

    public final boolean Zk1(List<? extends InterfaceC20899116ja> list) {
        int iIntValue;
        C20896416j9 c20896416j9 = C20896416j9.LIZ;
        c20896416j9.getClass();
        if (!((Boolean) C20896416j9.LIZJ.getValue(c20896416j9, C20896416j9.LIZIZ[0])).booleanValue()) {
            return true;
        }
        List<C20896316j8> listEmptyList = (List) this.h.getValue();
        if ((listEmptyList != null || (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) != null) && listEmptyList.size() == 0) {
            return true;
        }
        if (list == null) {
            return false;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (C20896316j8 c20896316j8 : listEmptyList) {
            String str = c20896316j8.LJI;
            if (str != null) {
                map.put(str, Integer.valueOf((int) c20896316j8.LJ));
                map2.put(str, c20896316j8.LJFF);
            }
        }
        for (InterfaceC20899116ja interfaceC20899116ja : list) {
            long jLIZIZ = C20884216hB.LIZIZ(interfaceC20899116ja);
            Integer num = (Integer) map.get(C20884216hB.LIZ(interfaceC20899116ja));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (jLIZIZ >= iIntValue) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(X.C20912516lk r7, com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine.Source r8, boolean r9) {
        /*
            r6 = this;
            if (r9 == 0) goto L6f
            if (r7 == 0) goto L6f
            java.util.List<com.bytedance.android.livesdk.link.model.IBattleDataScore> r0 = r7.LIZJ
            boolean r0 = r6.Zk1(r0)
            if (r0 == 0) goto L6f
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r6.f4305m
            java.util.List<com.bytedance.android.livesdk.link.model.IBattleDataScore> r0 = r7.LIZJ
            r4 = 0
            if (r0 == 0) goto L77
            java.util.Iterator r3 = r0.iterator()
        L17:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.16ja r0 = (X.InterfaceC20899116ja) r0
            java.lang.String r1 = X.C20884216hB.LIZ(r0)
            X.16k1 r0 = r6.e
            if (r0 == 0) goto L73
            X.16ge r0 = r0.LLLLZLL()
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.LIZJ()
        L36:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L17
        L3c:
            com.bytedance.android.livesdk.link.model.IBattleDataScore r2 = (com.bytedance.android.livesdk.link.model.IBattleDataScore) r2
            if (r2 == 0) goto L77
            boolean r0 = r2.getNewScoreOpen()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L48:
            r5.setValue(r0)
            com.bytedance.ies.sdk.widgets.NextLiveData<java.util.List<X.16j8>> r1 = r6.g
            java.util.List<com.bytedance.android.livesdk.link.model.IBattleDataScore> r0 = r7.LIZJ
            if (r0 == 0) goto L55
            java.util.List r4 = X.C20895716j2.LIZ(r0)
        L55:
            r1.setValue(r4)
            r6.cl1()
            java.util.List<com.bytedance.android.livesdk.link.model.IBattleDataScore> r4 = r7.LIZJ
            if (r4 == 0) goto L6f
            com.bytedance.ies.sdk.widgets.NextLiveData<X.16uJ> r3 = r6.i
            X.16uJ r2 = new X.16uJ
            com.bytedance.android.livesdk.link.model.IBreakthroughInfo r1 = r7.LJIIIIZZ
            int r0 = r8.ordinal()
            r2.<init>(r4, r1, r0)
            r3.setValue(r2)
        L6f:
            r6.bl1()
            return
        L73:
            r0 = r4
            goto L36
        L75:
            r2 = r4
            goto L3c
        L77:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20895816j3.al1(X.16lk, com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine$Source, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0sne, X.16j4] */
    public C20895816j3(MutableLiveData pkSideEffect, MutableLiveData baseScoreState, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA) {
        Observable observableI91;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(pkSideEffect, "pkSideEffect");
        Intrinsics.checkNotNullParameter(baseScoreState, "baseScoreState");
        this.b = pkSideEffect;
        this.c = baseScoreState;
        this.d = interfaceC20896516jA;
        this.e = interfaceC20901816k1;
        this.f = interfaceC1641590siA;
        NextLiveData<List<C20896316j8>> nextLiveData = new NextLiveData<>();
        this.g = nextLiveData;
        this.h = nextLiveData;
        NextLiveData<C20965616uJ> nextLiveData2 = new NextLiveData<>();
        this.i = nextLiveData2;
        this.j = nextLiveData2;
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f4305m = new MutableLiveData<>();
        this.o = new HashMap<>();
        ?? r6 = new InterfaceC1644990sne() { // from class: X.16j4
            @Override // X.InterfaceC1644990sne
            public final void LIZIZ(C20896016j5 result) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(result, "result");
                C1644750snG c1644750snG = result.LJ;
                if (c1644750snG != null && (str = c1644750snG.LIZJ) != null && str.length() > 0 && result.LIZJ && (this.a.b.getValue() instanceof C20959016tF)) {
                    HashMap<String, Long> map = this.a.o;
                    C1644750snG c1644750snG2 = result.LJ;
                    if (c1644750snG2 != null) {
                        str2 = c1644750snG2.LIZJ;
                    } else {
                        str2 = null;
                    }
                    map.put(str2, Long.valueOf(C946800adX.LIZIZ()));
                }
            }
        };
        this.p = r6;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.q = compositeDisposable;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 116);
        this.r = aObjectS180S0100000_43;
        if (interfaceC1641590siA != null && (observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZIZ(C2482709hO.LJFF), false, null)) != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new PkBaseScoreDataContext$1(this), 685))) != null) {
            DisposableKt.bind(disposableSubscribe, compositeDisposable);
        }
        ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).addGiftSendResultListener(r6);
        pkSideEffect.observeForever(aObjectS180S0100000_43);
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 36)), compositeDisposable);
    }
}
