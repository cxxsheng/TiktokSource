package com.bytedance.android.live.liveinteract.revenue.paid;

import X.C0AZZ;
import X.C0C7H;
import X.C294890BaO;
import X.C309430Bxq;
import X.C312800C7v;
import X.InterfaceC307300BuP;
import X.InterfaceC309610By8;
import X.InterfaceC309940Byf;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PaidLinkManager implements InterfaceC307300BuP {
    public static final /* synthetic */ int LJII = 0;
    public final boolean LIZ;
    public Disposable LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final Map<String, Long> LJ = new HashMap();
    public final CopyOnWriteArrayList<InterfaceC309610By8> LJFF = new CopyOnWriteArrayList<>();
    public ILinkPlayerInfoBridge LJI;

    @Override // X.InterfaceC307300BuP
    public final void LJFF() {
        this.LJI = null;
    }

    @Override // X.InterfaceC307300BuP
    public final long LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC307300BuP
    public final Map<String, Long> LJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC307300BuP
    public final boolean LIZLLL() {
        if (this.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJFF.clear();
    }

    public final void LJI() {
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        this.LIZIZ = ObservableCompat.LIZ(0L, 1000L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 342), 165));
    }

    public final boolean LJIIIZ() {
        if (this.LIZ) {
            return false;
        }
        if (!C0C7H.LJIIJ().LJIIL()) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isEngineOn()) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC307300BuP
    public final void LIZ(InterfaceC309610By8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF.add(listener);
    }

    @Override // X.InterfaceC307300BuP
    public final void LIZIZ(InterfaceC309610By8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF.remove(listener);
    }

    public PaidLinkManager(boolean z) {
        this.LIZ = z;
    }

    public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
        String idString;
        Object idString2;
        Intrinsics.checkNotNullParameter(list, "list");
        if (LJIIIZ()) {
            Iterator<T> it = list.iterator();
            while (true) {
                idString2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                }
                if (Intrinsics.areEqual(idString2, C309430Bxq.LJJJJZI())) {
                    idString2 = next;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) idString2;
            if (iLinkPlayerInfoBridge != null) {
                long expectLeaveTime = iLinkPlayerInfoBridge.getExpectLeaveTime();
                this.LIZJ = expectLeaveTime;
                if (expectLeaveTime != 0) {
                    long jLJIIL = C294890BaO.LJIIL(iLinkPlayerInfoBridge);
                    long j = 1000;
                    long j2 = (expectLeaveTime - jLJIIL) * j;
                    this.LIZLLL = j2;
                    if (j2 <= 0) {
                        this.LIZLLL = 0L;
                    }
                    Iterator<InterfaceC309610By8> it2 = this.LJFF.iterator();
                    while (it2.hasNext()) {
                        it2.next().LJJLI(this.LIZLLL);
                    }
                    LJII(Long.valueOf(jLJIIL), false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onlineListChange selfRemainingTime=");
                    sb.append(this.LIZLLL / j);
                    sb.append("s  selfExpectLeaveTime=");
                    sb.append(expectLeaveTime);
                    ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
                }
            }
        }
        HashMap map = new HashMap();
        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 : list) {
            IBaseUser user2 = iLinkPlayerInfoBridge2.getUser();
            if (user2 != null && (idString = user2.getIdString()) != null) {
                long expectLeaveTime2 = iLinkPlayerInfoBridge2.getExpectLeaveTime();
                long jLJIIL2 = C294890BaO.LJIIL(iLinkPlayerInfoBridge2);
                if (expectLeaveTime2 != 0) {
                    long j3 = (expectLeaveTime2 - jLJIIL2) * 1000;
                    if (j3 <= 0) {
                        j3 = 0;
                    }
                    map.put(idString, Long.valueOf(j3));
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateCountDown uid=");
            sb2.append((String) entry.getKey());
            sb2.append(" remaining=");
            sb2.append(((Number) entry.getValue()).longValue());
            ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb2));
        }
        ((HashMap) this.LJ).clear();
        ((HashMap) this.LJ).putAll(map);
        Iterator<InterfaceC309610By8> it3 = this.LJFF.iterator();
        while (it3.hasNext()) {
            it3.next().LLZZZIL(this.LJ);
        }
    }

    public final void LJII(Long l, boolean z) {
        long j = this.LIZLLL;
        if (j < 1000) {
            if (z) {
                C0AZZ.LIZIZ(j, this.LIZJ);
            } else {
                C0AZZ.LIZ(j, this.LIZJ, l);
            }
            if (C309430Bxq.LJIJJLI()) {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ != null) {
                    interfaceC309940ByfLIZ.S7(203, true, true, null);
                    return;
                }
                return;
            }
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ2 == null) {
                return;
            }
            interfaceC309940ByfLIZ2.S7(203, true, false, null);
        }
    }
}
