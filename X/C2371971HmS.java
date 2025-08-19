package X;

import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CustomRequest;
import android.ss.com.vboost.VboostListener;
import android.ss.com.vboost.request.c;
import android.ss.com.vboost.request.g;
import android.util.SparseBooleanArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* renamed from: X.1HmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371971HmS {
    public static final C2371951HmQ LJIIIZ = new C2371871HmI<Boolean>() { // from class: X.1HmQ
        @Override // X.C2371871HmI
        public final Boolean LIZIZ() {
            if (C2372041HmZ.LJ.LIZ() != null) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
    };
    public static volatile C2371941HmP LJIIJ = new C2371871HmI<Boolean>() { // from class: X.1HmP
        @Override // X.C2371871HmI
        public final Boolean LIZIZ() {
            if (CapabilityScheduler.getInitialConfigProvider() != null && CapabilityScheduler.getInitialConfigProvider().getSwitch() != null) {
                return CapabilityScheduler.getInitialConfigProvider().getSwitch();
            }
            return Boolean.TRUE;
        }
    };
    public final Map<CapabilityType, TreeSet<C2371981HmT>> LIZ = new HashMap();
    public final transient ReentrantLock LIZIZ;
    public final Map<CapabilityType, C2371981HmT> LIZJ;
    public final TransmitScheduledThreadPoolExecutor LIZLLL;
    public final ConcurrentHashMap<C2371981HmT, CustomRequest> LJ;
    public final ConcurrentHashMap<CustomRequest, C2371981HmT> LJFF;
    public final C2371931HmO LJI;
    public final C2371891HmK LJII;
    public final C2371861HmH LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1HmO] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1HmK] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1HmH] */
    public C2371971HmS() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZIZ = reentrantLock;
        reentrantLock.newCondition();
        this.LIZJ = new HashMap();
        this.LIZLLL = null;
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new C2371871HmI<SparseBooleanArray>() { // from class: X.1HmO
            @Override // X.C2371871HmI
            public final SparseBooleanArray LIZIZ() {
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                if (CapabilityScheduler.getInitialConfigProvider() != null && CapabilityScheduler.getInitialConfigProvider().getAllowedScenes() != null) {
                    Iterator<Integer> it = CapabilityScheduler.getInitialConfigProvider().getAllowedScenes().iterator();
                    while (it.hasNext()) {
                        sparseBooleanArray.append(it.next().intValue(), true);
                    }
                }
                return sparseBooleanArray;
            }
        };
        this.LJII = new C2371871HmI<WeakReference<VboostListener.VboostApplogListener>>() { // from class: X.1HmK
            @Override // X.C2371871HmI
            public final WeakReference<VboostListener.VboostApplogListener> LIZIZ() {
                if (CapabilityScheduler.getInitialConfigProvider() != null && CapabilityScheduler.getInitialConfigProvider().getApplogListener() != null) {
                    return new WeakReference<>(CapabilityScheduler.getInitialConfigProvider().getApplogListener());
                }
                return null;
            }
        };
        this.LJIIIIZZ = new InterfaceC2371851HmG() { // from class: X.1HmH
            @Override // X.InterfaceC2371851HmG
            public final void LIZ(JSONObject jSONObject) {
                if (LIZ() == null || LIZ().get() == null) {
                    return;
                }
                LIZ().get().onInternalEventV3("vboost_event_launch", jSONObject, "4160", "vboost", "behavior");
            }
        };
        this.LIZLLL = new TransmitScheduledThreadPoolExecutor(2);
    }

    public static boolean LJFF(CapabilityType capabilityType) {
        if (!LJIIIZ.LIZ().booleanValue()) {
            C2371831HmE.LIZ("RequestManager");
            return false;
        }
        C2372041HmZ c2372041HmZLIZLLL = C2372041HmZ.LIZLLL();
        c2372041HmZLIZLLL.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name:");
        sb.append(capabilityType.getName());
        sb.append("  index:");
        sb.append(capabilityType.getIndex());
        StringBuilderCache.release(sb);
        C2371831HmE.LIZ("c");
        c2372041HmZLIZLLL.LIZJ.getClass();
        return ((HashSet) C2372121Hmh.LIZ).contains(capabilityType);
    }

    public final boolean LJI(C2371981HmT c2371981HmT) {
        g gVar;
        C2371981HmT c2371981HmT2 = (C2371981HmT) ((HashMap) this.LIZJ).get(c2371981HmT.a);
        boolean z = true;
        if (this.LIZJ != null && c2371981HmT2 != null) {
            if ((r1 = C2372011HmW.LIZIZ[c2371981HmT.o.ordinal()]) != 1) {
                z = false;
                gVar = c2371981HmT.l;
                if ((gVar == g.USE_OURS && gVar != g.USE_PROVIDERS) || c2371981HmT.LIZIZ() > 50) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Should notify provider:");
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    C2371831HmE.LIZ("RequestManager");
                }
            } else {
                z = false;
                gVar = c2371981HmT.l;
                return gVar == g.USE_OURS ? false : false;
            }
        }
        return z;
    }

    public final void LIZ(CapabilityType capabilityType) {
        if (LJIIJ.LIZ().booleanValue()) {
            boolean zBooleanValue = LJIIIZ.LIZ().booleanValue();
            C2371831HmE.LIZ("RequestManager");
            if (!zBooleanValue) {
                return;
            }
            this.LIZIZ.lock();
            try {
                TreeSet treeSet = (TreeSet) ((HashMap) this.LIZ).get(capabilityType);
                if (treeSet != null) {
                    Iterator it = treeSet.iterator();
                    while (it.hasNext()) {
                        C2371981HmT c2371981HmT = (C2371981HmT) it.next();
                        CallableC2372071Hmc callableC2372071Hmc = c2371981HmT.r;
                        if (callableC2372071Hmc != null) {
                            callableC2372071Hmc.b.cancel(true);
                        }
                        it.remove();
                        this.LJ.remove(c2371981HmT);
                    }
                }
                C2371981HmT c2371981HmT2 = (C2371981HmT) ((HashMap) this.LIZJ).get(capabilityType);
                if (c2371981HmT2 != null) {
                    CallableC2372071Hmc callableC2372071Hmc2 = c2371981HmT2.r;
                    if (callableC2372071Hmc2 != null) {
                        callableC2372071Hmc2.b.cancel(true);
                    }
                    this.LIZLLL.submit(new CallableC2372111Hmg((C2371981HmT) ((HashMap) this.LIZJ).get(capabilityType)));
                    this.LJ.remove(c2371981HmT2);
                    ((HashMap) this.LIZJ).remove(capabilityType);
                }
            } finally {
                this.LIZIZ.unlock();
            }
        }
    }

    public final void LIZIZ(CustomRequest customRequest) {
        if (LJIIJ.LIZ().booleanValue()) {
            if (!LJIIIZ.LIZ().booleanValue()) {
                C2371831HmE.LIZ("RequestManager");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel custom request ");
            sb.append(this.LJ.size());
            StringBuilderCache.release(sb);
            C2371831HmE.LIZ("RequestManager");
            for (Map.Entry<C2371981HmT, CustomRequest> entry : this.LJ.entrySet()) {
                if (entry.getValue() == customRequest) {
                    C2371981HmT key = entry.getKey();
                    key.j = true;
                    this.LIZIZ.lock();
                    try {
                        TreeSet treeSet = (TreeSet) ((HashMap) this.LIZ).get(key.a);
                        if (treeSet != null && treeSet.contains(key)) {
                            treeSet.remove(key);
                            CallableC2372071Hmc callableC2372071Hmc = key.r;
                            if (callableC2372071Hmc != null) {
                                callableC2372071Hmc.b.cancel(true);
                            }
                        }
                        if (((HashMap) this.LIZJ).get(key.a) != null) {
                            C2371831HmE.LIZ("RequestManager");
                            CallableC2372071Hmc callableC2372071Hmc2 = ((C2371981HmT) ((HashMap) this.LIZJ).get(key.a)).r;
                            if (callableC2372071Hmc2 != null) {
                                callableC2372071Hmc2.b.cancel(true);
                            }
                            this.LIZLLL.submit(new CallableC2372111Hmg(key));
                            this.LJ.remove(((HashMap) this.LIZJ).get(key.a));
                            ((HashMap) this.LIZJ).remove(key.a);
                        }
                        this.LIZIZ.unlock();
                        g gVar = key.l;
                        if (gVar == g.USE_PROVIDERS || gVar == g.USER_CANCEL) {
                            if (key.f4995m == c.DIRECT) {
                                C2371991HmU.LIZ(key);
                            } else {
                                this.LIZLLL.submit(new CallableC2372111Hmg(key));
                            }
                        }
                        this.LJ.remove(entry.getKey());
                        return;
                    } catch (Throwable th) {
                        this.LIZIZ.unlock();
                        throw th;
                    }
                }
            }
        }
    }

    public final void LJ(CapabilityType capabilityType) {
        boolean z;
        C2371831HmE.LIZ("RequestManager");
        TreeSet treeSet = (TreeSet) ((HashMap) this.LIZ).get(capabilityType);
        if (treeSet != null) {
            treeSet.toString();
        }
        C2371831HmE.LIZ("RequestManager");
        if (treeSet != null && !treeSet.isEmpty()) {
            final C2371981HmT c2371981HmT = (C2371981HmT) treeSet.pollFirst();
            c2371981HmT.q = System.currentTimeMillis();
            g gVar = c2371981HmT.l;
            g gVar2 = g.USE_OURS;
            if (gVar == gVar2 && c2371981HmT.LIZIZ() > 50) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Should set timeout task:");
            sb.append(z);
            StringBuilderCache.release(sb);
            C2371831HmE.LIZ("RequestManager");
            if (z) {
                C2371831HmE.LIZ("RequestManager");
                CallableC2372071Hmc callableC2372071Hmc = new CallableC2372071Hmc(c2371981HmT);
                callableC2372071Hmc.b = this.LIZLLL.schedule(callableC2372071Hmc, c2371981HmT.LIZIZ(), TimeUnit.MILLISECONDS);
                c2371981HmT.r = callableC2372071Hmc;
                c2371981HmT.c = c2371981HmT.LIZIZ();
            }
            if (LJI(c2371981HmT)) {
                if (c2371981HmT.l == gVar2 && c2371981HmT.LIZIZ() <= 50) {
                    LJ(c2371981HmT.a);
                    return;
                }
                C2371831HmE.LIZ("RequestManager");
                this.LIZLLL.submit(new Callable<Integer>(c2371981HmT) { // from class: X.1HmV
                    public final C2371981HmT a;

                    {
                        this.a = c2371981HmT;
                    }

                    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Hmh, X.1Hmj] */
                    @Override // java.util.concurrent.Callable
                    public final Integer call() {
                        ?? r0;
                        if (C2372041HmZ.LIZLLL().LIZ(this.a)) {
                            if (!this.a.j) {
                                C2372091Hme c2372091HmeLIZJ = C2372041HmZ.LIZLLL().LIZJ(this.a);
                                if (c2372091HmeLIZJ != null && (r0 = c2372091HmeLIZJ.LIZIZ) != 0) {
                                    r0.LIZ(c2372091HmeLIZJ);
                                }
                            } else {
                                C2372041HmZ.LIZLLL().LIZIZ(this.a);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("no provider support this ability ");
                            sb2.append(this.a.a);
                            StringBuilderCache.release(sb2);
                            C2371831HmE.LIZ("b");
                        }
                        C2371961HmR.LIZ.LIZLLL(this.a, false);
                        return null;
                    }
                });
                ((HashMap) this.LIZJ).put(c2371981HmT.a, c2371981HmT);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Type inference failed for: r0v133, types: [X.1Hmm] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.ss.com.vboost.CustomRequest r10) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2371971HmS.LIZJ(android.ss.com.vboost.CustomRequest):java.lang.Object");
    }

    public final void LIZLLL(C2371981HmT c2371981HmT, boolean z) {
        C2371831HmE.LIZ("RequestManager");
        this.LIZIZ.lock();
        if (z) {
            try {
                this.LJFF.remove(c2371981HmT.s);
            } finally {
                this.LIZIZ.unlock();
            }
        }
        if (c2371981HmT.r == null || z) {
            this.LJ.remove(c2371981HmT);
            ((HashMap) this.LIZJ).remove(c2371981HmT.a);
            TreeSet treeSet = (TreeSet) ((HashMap) this.LIZ).get(c2371981HmT.a);
            if (treeSet != null && !treeSet.isEmpty()) {
                LJ(c2371981HmT.a);
            }
        }
    }
}
