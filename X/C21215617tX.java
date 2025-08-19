package X;

import Y.AComparatorS93S0000000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS159S0300000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS345S0200000_43;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21215617tX implements InterfaceC21216117tc<String>, InterfaceC1645930spA {
    public static C21215617tX h;
    public final C1646290spk a;
    public boolean b;
    public int e;
    public int f;
    public final Map<Long, C21215717tY> c = new ConcurrentHashMap();
    public final List<InterfaceC21216417tf> d = new ArrayList();
    public final C21216317te<C21215217tT> g = new C21216317te<>(new AComparatorS93S0000000_43(0));

    @Override // X.InterfaceC1645930spA
    public final void LIZLLL() {
        this.b = true;
    }

    @Override // X.InterfaceC1645930spA
    public final void LJIIIZ() {
        this.b = false;
    }

    @Override // X.InterfaceC1645930spA
    public final InterfaceC21216617th LIZIZ() {
        return this.a.LIZ;
    }

    @Override // X.InterfaceC1645930spA
    public final void cancelAllDownload() {
        clear();
        LJIIJ();
    }

    @Override // X.InterfaceC1645930spA
    public final void clear() {
        ((ConcurrentHashMap) this.c).clear();
    }

    public final void LJIIJ() {
        while (this.g.LIZ.peek() != null) {
            C21215217tT c21215217tTPoll = this.g.LIZ.poll();
            if (c21215217tTPoll != null) {
                C21215717tY c21215717tY = (C21215717tY) ((ConcurrentHashMap) this.c).get(Long.valueOf(c21215217tTPoll.LIZ));
                if (c21215717tY != null) {
                    Iterator<T> it = c21215717tY.LIZIZ().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC21216517tg) it.next()).LIZ(c21215217tTPoll.LIZ);
                    }
                    ((ConcurrentHashMap) this.c).remove(Long.valueOf(c21215217tTPoll.LIZ));
                }
            }
        }
    }

    public final void LJIIJJI() {
        if (this.e < this.a.LJ && !this.g.LIZ.isEmpty()) {
            int i = this.f;
            int i2 = this.a.LJFF;
            if (1 <= i2 && i2 <= i) {
                LJIIJ();
                this.f = 0;
                return;
            }
            C21215217tT c21215217tTPoll = this.g.LIZ.poll();
            if (c21215217tTPoll == null) {
                if (!this.g.LIZ.isEmpty()) {
                    LJIIJJI();
                }
            } else {
                if (this.b && c21215217tTPoll.LJIIIIZZ == 1) {
                    LJIIL(0L, new AObjectS345S0200000_43(c21215217tTPoll, this, 3));
                    LJIIJJI();
                    return;
                }
                c21215217tTPoll.LJIIJ = System.currentTimeMillis();
                if (LJ(c21215217tTPoll)) {
                    LJIIL(0L, new AObjectS345S0200000_43(c21215217tTPoll, this, 0));
                    LJIIJJI();
                } else {
                    this.e++;
                    C1646290spk c1646290spk = this.a;
                    c1646290spk.LIZIZ.LIZ(c21215217tTPoll, c1646290spk).LIZ(c21215217tTPoll, this);
                }
            }
        }
    }

    @Override // X.InterfaceC1645930spA
    public final void LIZJ(InterfaceC21216417tf interfaceC21216417tf) {
        if (interfaceC21216417tf != null && !((ArrayList) this.d).contains(interfaceC21216417tf)) {
            ((ArrayList) this.d).add(interfaceC21216417tf);
        }
    }

    public C21215617tX(C1646290spk c1646290spk) {
        this.a = c1646290spk;
    }

    public final String LIZ(C21215217tT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String strLIZIZ = this.a.LIZ.LIZIZ(request);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZ = C604902Hk.LIZ(strLIZIZ);
        if (!request.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(C21244217y9.LIZ(request.LIZIZ[0]));
            return StringBuilderCache.release(sb);
        }
        return strLIZ;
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
        String strLIZ = C604902Hk.LIZ(this.a.LIZ.LIZIZ(c21215217tT));
        InterfaceC21128017fP interfaceC21128017fP = (InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(".fetched");
        return interfaceC21128017fP.r1(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC21216117tc
    public final void LJI(C21215217tT request, BaseGetResourceException error) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        if (LJ(request)) {
            this.e--;
            LJIIJJI();
        } else {
            LJIIL(0L, new AObjectS159S0300000_43(this, request, error, 0));
        }
    }

    @Override // X.InterfaceC1645930spA
    public final String LJIIIIZZ(C21215217tT c21215217tT, boolean z) {
        if (LJ(c21215217tT)) {
            return LIZ(c21215217tT);
        }
        if (z) {
            long j = c21215217tT.LIZ;
            if (!((ConcurrentHashMap) this.c).containsKey(Long.valueOf(j))) {
                C21215717tY c21215717tY = new C21215717tY(c21215217tT);
                ((ConcurrentHashMap) this.c).put(Long.valueOf(j), c21215717tY);
                c21215217tT.LIZJ();
                C1646290spk c1646290spk = this.a;
                c1646290spk.LIZIZ.LIZ(c21215217tT, c1646290spk).LIZ(c21215217tT, this);
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC21216117tc
    public final void LJFF(C21215217tT request, String s) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(s, "s");
        String strLIZ = C604902Hk.LIZ(this.a.LIZ.LIZIZ(request));
        InterfaceC21128017fP interfaceC21128017fP = (InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(".fetched");
        interfaceC21128017fP.LJJIFFI(StringBuilderCache.release(sb));
        LJIIL(0L, new AObjectS345S0200000_43(request, this, 1));
    }

    public final void LJIIL(Long l, Function0 function0) {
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
        observableJust.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(function0, (Function0<Unit>) 16), 41));
    }

    @Override // X.InterfaceC1645930spA
    public final void LJII(C21215217tT c21215217tT, C21212317t0 c21212317t0) {
        Object objPut;
        if (this.b && c21215217tT.LJIIIIZZ == 1) {
            c21212317t0.LIZ(c21215217tT.LIZ);
            return;
        }
        if (LJ(c21215217tT)) {
            c21212317t0.LIZLLL(c21215217tT.LIZ, LIZ(c21215217tT));
            return;
        }
        long j = c21215217tT.LIZ;
        C21215717tY c21215717tY = (C21215717tY) ((ConcurrentHashMap) this.c).get(Long.valueOf(j));
        if (c21215717tY != null) {
            C21215217tT c21215217tT2 = c21215717tY.LIZ;
            if (c21215217tT2.LJIIIIZZ < c21215217tT.LJIIIIZZ) {
                c21215217tT.LIZJ();
                this.g.LIZ.remove(c21215217tT2);
                this.g.LIZ.add(c21215217tT);
                C21215717tY c21215717tY2 = new C21215717tY(c21215217tT);
                List<InterfaceC21216517tg> list = c21215717tY.LIZIZ();
                Intrinsics.checkNotNullParameter(list, "list");
                if (true ^ list.isEmpty()) {
                    ((CopyOnWriteArrayList) c21215717tY2.LIZIZ).addAll(list);
                }
                c21215717tY2.LIZ(c21212317t0);
                ((ConcurrentHashMap) this.c).remove(Long.valueOf(j));
                objPut = ((ConcurrentHashMap) this.c).put(Long.valueOf(j), c21215717tY2);
            } else {
                c21215217tT2.LIZJ();
                c21215717tY.LIZ(c21212317t0);
                objPut = Unit.INSTANCE;
            }
            if (objPut != null) {
                return;
            }
        }
        C21215717tY c21215717tY3 = new C21215717tY(c21215217tT);
        c21215717tY3.LIZ(c21212317t0);
        ((ConcurrentHashMap) this.c).put(Long.valueOf(j), c21215717tY3);
        c21215217tT.LIZJ();
        this.g.LIZ.add(c21215217tT);
        LJIIJJI();
    }
}
