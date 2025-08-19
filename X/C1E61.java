package X;

import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.RipsOptExperiment;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RootLogic;
import com.ss.android.ugc.aweme.rips.TaskManager;
import com.ss.android.ugc.aweme.rips2.RipsCore;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E61, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E61 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RipsCore a;

    public C1E61(RipsCore ripsCore) {
        this.a = ripsCore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJI.post(new Runnable() { // from class: X.1E5o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object next;
                List<? extends C0MRO> listEmptyList;
                List<C1E62> listEmptyList2;
                C1737900vDV.LIZIZ("RipsVM_CallFirstFrame");
                RipsCore ripsCore = this.a.a;
                if (!ripsCore.LJIILIIL) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C19527011Ld c19527011Ld = ripsCore.LJIILJJIL;
                    if (c19527011Ld.LJ == 0) {
                        c19527011Ld.LJ = jCurrentTimeMillis;
                    }
                    Iterator it = ((ArrayList) ripsCore.LJIIJJI).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof C2279931E5s) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof C2279931E5s)) {
                        next = null;
                    }
                    C2279931E5s c2279931E5s = (C2279931E5s) next;
                    if (c2279931E5s != null) {
                        InterfaceC1738350vEE interfaceC1738350vEE = c2279931E5s.LIZIZ;
                        if (interfaceC1738350vEE != null && (interfaceC1738350vEE instanceof RootLogic)) {
                            listEmptyList2 = ((RootLogic) interfaceC1738350vEE).getServiceLogicsAfterFirstFrame$rips_release();
                            HashMap map = new HashMap();
                            for (C1E62 c1e62 : listEmptyList2) {
                                Class<? extends RipsServiceLogic> target = c1e62.LIZ;
                                if (target != null) {
                                    while (target != RipsServiceLogic.class) {
                                        target = target.getSuperclass();
                                        Intrinsics.checkNotNullExpressionValue(target, "target");
                                        map.put(target, c1e62.LIZIZ);
                                    }
                                }
                            }
                            c2279931E5s.LIZLLL.LIZ.getRipsContext().LJI().LIZLLL(HashMap.class, map, "service_logic_register_after_first_frame");
                        } else {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        listEmptyList = c2279931E5s.LIZLLL(listEmptyList2);
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    TaskManager taskManager = ripsCore.LJIIJ;
                    if (taskManager != null) {
                        taskManager.LIZ(listEmptyList);
                    }
                    if (((Boolean) RipsOptExperiment.LIZ.getValue()).booleanValue()) {
                        TaskManager taskManager2 = ripsCore.LJIIJ;
                        if (taskManager2 != null) {
                            taskManager2.LJ();
                        }
                    } else {
                        TaskManager taskManager3 = ripsCore.LJIIJ;
                        if (taskManager3 != null) {
                            taskManager3.LIZLLL();
                        }
                    }
                    if (c2279931E5s != null) {
                        Iterator<RipsServiceLogic> it2 = c2279931E5s.LJII.iterator();
                        while (it2.hasNext()) {
                            c2279931E5s.LJ.LIZLLL.LIZIZ(it2.next());
                        }
                        Iterator<RipsServiceLogic> it3 = c2279931E5s.LJII.iterator();
                        while (it3.hasNext()) {
                            RipsServiceLogic next2 = it3.next();
                            C19527011Ld c19527011Ld2 = c2279931E5s.LJ.LJIILJJIL;
                            String simpleName = next2.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "it::class.java.simpleName");
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (next2.needFirstFrameOpt()) {
                                next2.onCreateOpt();
                            } else {
                                next2.onCreate();
                            }
                            c19527011Ld2.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_active_service_logic_detail", simpleName);
                        }
                        ((LifecycleOwner) c2279931E5s.LJ.LIZLLL.get(LifecycleOwner.class, null)).getLifecycle().addObserver(new C1711150uWM(c2279931E5s.LJII));
                    }
                    Iterator it4 = ((ArrayList) ripsCore.LJIIJJI).iterator();
                    while (it4.hasNext()) {
                        C2279971E5w c2279971E5w = (C2279971E5w) it4.next();
                        if (c2279971E5w.LIZLLL.LIZ.getDisplayTiming() != DisplayTiming.WithFirstFrame) {
                            c2279971E5w.LIZLLL.LIZ.onAttach();
                        }
                    }
                    Iterator it5 = ((ArrayList) ripsCore.LJIIJJI).iterator();
                    while (it5.hasNext()) {
                        C2279971E5w c2279971E5w2 = (C2279971E5w) it5.next();
                        if (c2279971E5w2.LIZLLL.LIZ.getDisplayTiming() == DisplayTiming.AfterFirstFrame) {
                            C2279881E5n c2279881E5n = c2279971E5w2.LIZLLL;
                            c2279881E5n.LIZLLL.LIZIZ(c2279881E5n.LIZ);
                        }
                    }
                    Iterator it6 = ((ArrayList) ripsCore.LJIIJJI).iterator();
                    while (it6.hasNext()) {
                        C2279971E5w c2279971E5w3 = (C2279971E5w) it6.next();
                        if (c2279971E5w3.LIZLLL.LIZ.getDisplayTiming() != DisplayTiming.WithFirstFrame) {
                            c2279971E5w3.LIZLLL.LIZ.activeLogic$rips_release();
                        }
                    }
                    ripsCore.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "rips_delay_publish_duration");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Iterator it7 = ((ArrayList) ripsCore.LJIIJJI).iterator();
                    while (it7.hasNext()) {
                        ((C2279971E5w) it7.next()).LIZJ();
                    }
                    ripsCore.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis2, "rips_dispatch_boot_finish_duration");
                    System.currentTimeMillis();
                }
                this.a.a.getClass();
            }
        });
    }
}
