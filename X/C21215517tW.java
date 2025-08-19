package X;

import O.O;
import Y.AComparatorS93S0000000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS159S0300000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS345S0200000_43;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21215517tW implements InterfaceC1645930spA, InterfaceC21216117tc<String> {
    public static C21215517tW j;
    public final Map<Long, C21215717tY> a;
    public final C1646290spk b;
    public int e;
    public int f;
    public boolean h;
    public final List<InterfaceC21216417tf> c = new ArrayList();
    public final ArrayDeque<C21215217tT> d = new ArrayDeque<>();
    public final InterfaceC21215417tV g = C21201217rD.LJIIIZ();
    public final C21216317te<C21215217tT> i = new C21216317te<>(new AComparatorS93S0000000_43(8));

    @Override // X.InterfaceC1645930spA
    public final void LIZLLL() {
        this.h = true;
    }

    @Override // X.InterfaceC1645930spA
    public final void LJIIIZ() {
        this.h = false;
    }

    @Override // X.InterfaceC1645930spA
    public final InterfaceC21216617th LIZIZ() {
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        return c1646290spk.LIZ;
    }

    @Override // X.InterfaceC1645930spA
    public final void cancelAllDownload() {
        clear();
        LJIILIIL();
    }

    @Override // X.InterfaceC1645930spA
    public final void clear() {
        this.a.clear();
    }

    public final void LJIIJJI() {
        C21215717tY c21215717tY;
        while (this.i.LIZ.peek() != null) {
            C21215217tT c21215217tTPoll = this.i.LIZ.poll();
            if (c21215217tTPoll != null && (c21215717tY = this.a.get(Long.valueOf(c21215217tTPoll.LIZ))) != null) {
                Iterator<InterfaceC21216517tg> it = c21215717tY.LIZIZ().iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c21215217tTPoll.LIZ);
                }
                this.a.remove(Long.valueOf(c21215217tTPoll.LIZ));
            }
        }
    }

    public final void LJIILIIL() {
        C21215717tY c21215717tY;
        this.d.iterator();
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        if (c1646290spk.LJI) {
            LJIIJJI();
            return;
        }
        while (this.d.firstOrNull() != null) {
            C21215217tT c21215217tTRemoveFirstOrNull = this.d.removeFirstOrNull();
            if (c21215217tTRemoveFirstOrNull != null && (c21215717tY = this.a.get(Long.valueOf(c21215217tTRemoveFirstOrNull.LIZ))) != null) {
                Iterator<InterfaceC21216517tg> it = c21215717tY.LIZIZ().iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c21215217tTRemoveFirstOrNull.LIZ);
                }
                this.a.remove(Long.valueOf(c21215217tTRemoveFirstOrNull.LIZ));
            }
        }
    }

    public final void LJIIL() {
        int i = this.e;
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        if (i < c1646290spk.LJ && !this.i.LIZ.isEmpty()) {
            C1646290spk c1646290spk2 = this.b;
            Intrinsics.checkNotNull(c1646290spk2);
            if (c1646290spk2.LJFF > 0) {
                int i2 = this.f;
                C1646290spk c1646290spk3 = this.b;
                Intrinsics.checkNotNull(c1646290spk3);
                if (i2 >= c1646290spk3.LJFF) {
                    LJIIJJI();
                    this.f = 0;
                    return;
                }
            }
            C21215217tT c21215217tTPoll = this.i.LIZ.poll();
            if (c21215217tTPoll == null) {
                if (!this.i.LIZ.isEmpty()) {
                    LJIIL();
                    return;
                }
                return;
            }
            if (this.h && c21215217tTPoll.LJIIIIZZ == 1) {
                LJIILL(null, new AObjectS345S0200000_43(this, c21215217tTPoll, 7));
                LJIIL();
                return;
            }
            c21215217tTPoll.LJIIJ = System.currentTimeMillis();
            if (LJ(c21215217tTPoll)) {
                Observable observableJust = Observable.just(Unit.INSTANCE);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                observableJust.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, c21215217tTPoll, 14), 252));
                LJIIL();
                return;
            }
            this.e++;
            LIZ(c21215217tTPoll);
        }
    }

    public final void LJIILLIIL() {
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        if (c1646290spk.LJI) {
            LJIIL();
            return;
        }
        int i = this.e;
        C1646290spk c1646290spk2 = this.b;
        Intrinsics.checkNotNull(c1646290spk2);
        if (i < c1646290spk2.LJ && !this.d.isEmpty()) {
            C1646290spk c1646290spk3 = this.b;
            Intrinsics.checkNotNull(c1646290spk3);
            if (c1646290spk3.LJFF > 0) {
                int i2 = this.f;
                C1646290spk c1646290spk4 = this.b;
                Intrinsics.checkNotNull(c1646290spk4);
                if (i2 >= c1646290spk4.LJFF) {
                    LJIILIIL();
                    this.f = 0;
                    return;
                }
            }
            C21215217tT c21215217tTRemoveFirstOrNull = this.d.removeFirstOrNull();
            if (c21215217tTRemoveFirstOrNull == null && !this.d.isEmpty()) {
                LJIILLIIL();
                return;
            }
            if (this.h) {
                Intrinsics.checkNotNull(c21215217tTRemoveFirstOrNull);
                if (!c21215217tTRemoveFirstOrNull.LJFF) {
                    LJIILL(null, new AObjectS345S0200000_43(this, c21215217tTRemoveFirstOrNull, 7));
                    LJIILLIIL();
                    return;
                }
            }
            Intrinsics.checkNotNull(c21215217tTRemoveFirstOrNull);
            c21215217tTRemoveFirstOrNull.LJIIJ = System.currentTimeMillis();
            if (LJ(c21215217tTRemoveFirstOrNull)) {
                LJIILLIIL();
            } else {
                this.e++;
                LIZ(c21215217tTRemoveFirstOrNull);
            }
        }
    }

    public final void LIZ(C21215217tT c21215217tT) {
        C1646290spk c1646290spk = this.b;
        if (c1646290spk == null) {
            return;
        }
        InterfaceC21216217td<String> interfaceC21216217tdLIZ = null;
        InterfaceC21215817tZ<String> interfaceC21215817tZ = c1646290spk.LIZIZ;
        if (interfaceC21215817tZ != null) {
            Intrinsics.checkNotNull(c1646290spk);
            interfaceC21216217tdLIZ = interfaceC21215817tZ.LIZ(c21215217tT, c1646290spk);
        }
        if ((interfaceC21216217tdLIZ instanceof InterfaceC21216217td) && interfaceC21216217tdLIZ != null) {
            interfaceC21216217tdLIZ.LIZ(c21215217tT, this);
        }
    }

    @Override // X.InterfaceC1645930spA
    public final void LIZJ(InterfaceC21216417tf interfaceC21216417tf) {
        if (interfaceC21216417tf != null && !((ArrayList) this.c).contains(interfaceC21216417tf)) {
            ((ArrayList) this.c).add(interfaceC21216417tf);
        }
    }

    public final void LJIILJJIL(C21215217tT c21215217tT) {
        AObjectS345S0200000_43 aObjectS345S0200000_43 = new AObjectS345S0200000_43(this, c21215217tT, 9);
        Intrinsics.checkNotNull(this.b);
        LJIILL(Long.valueOf(r0.LIZLLL * 1000), aObjectS345S0200000_43);
    }

    public C21215517tW(C1646290spk c1646290spk) {
        this.a = new LinkedHashMap();
        this.b = c1646290spk;
        Intrinsics.checkNotNull(c1646290spk);
        if (c1646290spk.LJI) {
            this.a = new ConcurrentHashMap();
        }
    }

    @Override // X.InterfaceC1645930spA
    public final boolean LJ(C21215217tT c21215217tT) {
        if (c21215217tT == null) {
            return false;
        }
        if (c21215217tT.LIZ() == 1) {
            return true;
        }
        if (c21215217tT.LIZ() == 2) {
            return false;
        }
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        String strLIZ = C604902Hk.LIZ(c1646290spk.LIZ.LIZIZ(c21215217tT));
        InterfaceC21128017fP interfaceC21128017fP = (InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(".fetched");
        return interfaceC21128017fP.r1(StringBuilderCache.release(sb));
    }

    public final String LJIIJ(C21215217tT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        String strLIZ = C604902Hk.LIZ(c1646290spk.LIZ.LIZIZ(request));
        if (!request.LJ) {
            try {
                new StringBuilder();
                strLIZ = O.C(strLIZ, C21244217y9.LIZ(request.LIZIZ[0]));
                return strLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.dow.new43", "gdowpat", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strLIZ;
    }

    @Override // X.InterfaceC21216117tc
    public final void LJFF(C21215217tT request, String s) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(s, "s");
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        String strLIZ = C604902Hk.LIZ(c1646290spk.LIZ.LIZIZ(request));
        InterfaceC21128017fP interfaceC21128017fP = (InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(".fetched");
        interfaceC21128017fP.LJJIFFI(StringBuilderCache.release(sb));
        LJIILL(null, new AObjectS345S0200000_43(this, request, 8));
    }

    @Override // X.InterfaceC21216117tc
    public final void LJI(C21215217tT request, BaseGetResourceException e) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(e, "e");
        if (LJ(request)) {
            this.e--;
            LJIILLIIL();
        } else {
            LJIILL(null, new AObjectS159S0300000_43(this, request, e, 1));
        }
    }

    @Override // X.InterfaceC1645930spA
    public final String LJIIIIZZ(C21215217tT c21215217tT, boolean z) {
        if (LJ(c21215217tT)) {
            return LJIIJ(c21215217tT);
        }
        if (z) {
            long j2 = c21215217tT.LIZ;
            if (!this.a.containsKey(Long.valueOf(j2))) {
                C21215717tY c21215717tY = new C21215717tY(c21215217tT);
                this.a.put(Long.valueOf(j2), c21215717tY);
                c21215217tT.LIZJ();
                LIZ(c21215217tT);
                return null;
            }
            return null;
        }
        return null;
    }

    public final void LJIILL(Long l, Function0 function0) {
        Observable<Long> observableJust;
        if (l != null && l.longValue() > 0) {
            long jLongValue = l.longValue();
            Scheduler schedulerComputation = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
            observableJust = Observable.timer(jLongValue, TimeUnit.MILLISECONDS, schedulerComputation);
            Intrinsics.checkNotNullExpressionValue(observableJust, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        } else {
            observableJust = Observable.just(Unit.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
        }
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        observableJust.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(function0, (Function0<Unit>) 96), 253));
    }

    @Override // X.InterfaceC1645930spA
    public final void LJII(C21215217tT c21215217tT, C21212317t0 c21212317t0) {
        C21215217tT c21215217tT2;
        C21215217tT c21215217tT3;
        C1646290spk c1646290spk = this.b;
        Intrinsics.checkNotNull(c1646290spk);
        if (c1646290spk.LJI) {
            if (this.h && c21215217tT.LJIIIIZZ == 1) {
                c21212317t0.LIZ(c21215217tT.LIZ);
                return;
            }
            if (LJ(c21215217tT)) {
                c21212317t0.LIZLLL(c21215217tT.LIZ, LJIIJ(c21215217tT));
                return;
            }
            long j2 = c21215217tT.LIZ;
            if (this.a.containsKey(Long.valueOf(j2))) {
                C21215717tY c21215717tY = this.a.get(Long.valueOf(j2));
                if (c21215717tY == null || (c21215217tT3 = c21215717tY.LIZ) == null) {
                    return;
                }
                if (c21215217tT3.LJIIIIZZ < c21215217tT.LJIIIIZZ) {
                    c21215217tT.LIZJ();
                    this.i.LIZ.remove(c21215217tT3);
                    this.i.LIZ.add(c21215217tT);
                    C21215717tY c21215717tY2 = new C21215717tY(c21215217tT);
                    Intrinsics.checkNotNull(c21215717tY);
                    List<InterfaceC21216517tg> list = c21215717tY.LIZIZ();
                    Intrinsics.checkNotNullParameter(list, "list");
                    if (!list.isEmpty()) {
                        ((CopyOnWriteArrayList) c21215717tY2.LIZIZ).addAll(list);
                    }
                    c21215717tY2.LIZ(c21212317t0);
                    this.a.remove(Long.valueOf(j2));
                    this.a.put(Long.valueOf(j2), c21215717tY2);
                    return;
                }
                c21215217tT3.LIZJ();
                Intrinsics.checkNotNull(c21215717tY);
                c21215717tY.LIZ(c21212317t0);
                return;
            }
            C21215717tY c21215717tY3 = new C21215717tY(c21215217tT);
            c21215717tY3.LIZ(c21212317t0);
            this.a.put(Long.valueOf(j2), c21215717tY3);
            c21215217tT.LIZJ();
            this.i.LIZ.add(c21215217tT);
            LJIIL();
            return;
        }
        if (this.h && !c21215217tT.LJFF) {
            c21212317t0.LIZ(c21215217tT.LIZ);
            return;
        }
        if (LJ(c21215217tT)) {
            c21212317t0.LIZLLL(c21215217tT.LIZ, LJIIJ(c21215217tT));
            return;
        }
        long j3 = c21215217tT.LIZ;
        if (this.h && this.a.containsKey(Long.valueOf(j3)) && c21215217tT.LJFF) {
            C21215717tY c21215717tY4 = this.a.get(Long.valueOf(j3));
            Intrinsics.checkNotNull(c21215717tY4);
            C21215217tT c21215217tT4 = c21215717tY4.LIZ;
            if (c21215217tT4 != null && !c21215217tT4.LJFF) {
                this.a.remove(Long.valueOf(j3));
            }
        }
        if (this.a.containsKey(Long.valueOf(j3))) {
            if (c21215217tT.LJFF) {
                C21215717tY c21215717tY5 = this.a.get(Long.valueOf(j3));
                if (c21215717tY5 != null && (c21215217tT2 = c21215717tY5.LIZ) != null && this.d.contains(c21215217tT2)) {
                    this.d.remove(c21215217tT2);
                }
                c21215217tT.LIZJ();
                this.d.addFirst(c21215217tT);
            }
            C21215717tY c21215717tY6 = this.a.get(Long.valueOf(j3));
            if (c21215717tY6 != null) {
                c21215717tY6.LIZ(c21212317t0);
                return;
            }
            return;
        }
        C21215717tY c21215717tY7 = new C21215717tY(c21215217tT);
        c21215717tY7.LIZ(c21212317t0);
        this.a.put(Long.valueOf(j3), c21215717tY7);
        c21215217tT.LIZJ();
        if (c21215217tT.LJFF) {
            this.d.addFirst(c21215217tT);
        } else {
            this.d.add(c21215217tT);
        }
        LJIILLIIL();
    }
}
