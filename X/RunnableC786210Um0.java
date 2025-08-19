package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.performance.base.CpuMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Um0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC786210Um0 implements Runnable {
    public CallbackRunnable _d_p;
    public final CpuMonitor a;

    @Override // java.lang.Runnable
    public final void run() {
        CpuMonitor.LIZ.getClass();
        boolean z = false;
        for (C786190Uly c786190UlyPoll = CpuMonitor.LJFF.poll(); c786190UlyPoll != null; c786190UlyPoll = CpuMonitor.LJFF.poll()) {
            int i = c786190UlyPoll.LIZ;
            if (i == 1) {
                ConcurrentHashMap<String, C786160Ulv> concurrentHashMap = CpuMonitor.LJI;
                C786160Ulv c786160Ulv = c786190UlyPoll.LIZIZ;
                concurrentHashMap.put(c786160Ulv.LIZ, c786160Ulv);
            } else if (i == 2) {
                CpuMonitor.LJI.remove(c786190UlyPoll.LIZIZ.LIZ);
            }
            z = true;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!z) {
            long j = CpuMonitor.LJ;
            if (j >= 0 && jUptimeMillis > j) {
                z = true;
            }
        }
        if (z) {
            ConcurrentHashMap<String, C786160Ulv> concurrentHashMap2 = CpuMonitor.LJI;
            if (concurrentHashMap2.size() > 0) {
                ArrayList arrayList = new ArrayList();
                Set<Map.Entry<String, C786160Ulv>> setEntrySet = concurrentHashMap2.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                Object value = null;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (jUptimeMillis > ((C786160Ulv) entry.getValue()).LIZIZ) {
                        arrayList.add(((C786160Ulv) entry.getValue()).LIZ);
                    } else if (value == null || ((C786160Ulv) value).LIZIZ > ((C786160Ulv) entry.getValue()).LIZIZ) {
                        value = entry.getValue();
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    CpuMonitor.LJI.remove(it2.next());
                }
                C786160Ulv c786160Ulv2 = (C786160Ulv) value;
                if (c786160Ulv2 != null) {
                    CpuMonitor.LJ = c786160Ulv2.LIZIZ;
                } else {
                    CpuMonitor.LJ = -1L;
                    CpuMonitor.LJI.clear();
                }
            } else {
                CpuMonitor.LJ = -1L;
            }
        }
        if (CpuMonitor.LJ >= 0) {
            CpuMonitor.LIZ.getClass();
            NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: X.0Um1
                @Override // com.ss.android.ugc.nimbleworker.Worker
                public final Worker.Result<Boolean> doWork() {
                    boolean z2;
                    C2336501GRh c2336501GRh;
                    synchronized (CpuMonitor.LIZ) {
                        z2 = false;
                        if (CpuMonitor.LIZLLL && CpuMonitor.LJII == null) {
                            try {
                                CpuMonitor.LJII = new C2336501GRh();
                                z2 = true;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.pe.ba.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                                CpuMonitor cpuMonitor = CpuMonitor.LIZ;
                                CpuMonitor.LJII = null;
                            }
                            c2336501GRh = CpuMonitor.LJII;
                        } else {
                            c2336501GRh = CpuMonitor.LJII;
                        }
                    }
                    if (c2336501GRh != null) {
                        if (z2) {
                            try {
                                c2336501GRh.LIZJ();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pad.pe.ba.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                                synchronized (CpuMonitor.LIZ) {
                                    CpuMonitor cpuMonitor2 = CpuMonitor.LIZ;
                                    CpuMonitor.LJII = null;
                                    return null;
                                }
                            }
                        } else {
                            try {
                                c2336501GRh.LIZLLL();
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.pad.pe.ba.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        try {
                            float fLIZIZ = c2336501GRh.LIZIZ();
                            Set<Map.Entry<String, C786160Ulv>> setEntrySet2 = CpuMonitor.LJI.entrySet();
                            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                            Iterator<T> it3 = setEntrySet2.iterator();
                            while (it3.hasNext()) {
                                InterfaceC786170Ulw interfaceC786170Ulw = ((C786160Ulv) ((Map.Entry) it3.next()).getValue()).LIZJ;
                                if (interfaceC786170Ulw != null) {
                                    interfaceC786170Ulw.update(fLIZIZ);
                                }
                            }
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.pad.pe.ba.CpuMonitor$updateOnce$1", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                            Set<Map.Entry<String, C786160Ulv>> setEntrySet3 = CpuMonitor.LJI.entrySet();
                            Intrinsics.checkNotNullExpressionValue(setEntrySet3, "<get-entries>(...)");
                            Iterator<T> it4 = setEntrySet3.iterator();
                            while (it4.hasNext()) {
                                InterfaceC786170Ulw interfaceC786170Ulw2 = ((C786160Ulv) ((Map.Entry) it4.next()).getValue()).LIZJ;
                                if (interfaceC786170Ulw2 != null) {
                                    interfaceC786170Ulw2.update(0.0f);
                                }
                            }
                        }
                    }
                    return null;
                }
            }, ResourceType.LOCAL_IO);
            ((InterfaceC786150Ulu) CpuMonitor.LIZJ.getValue()).postDelayed(new RunnableC786210Um0(this.a), CpuMonitor.LIZIZ);
        } else {
            synchronized (this.a) {
                CpuMonitor.LJII = null;
                CpuMonitor.LIZLLL = false;
            }
        }
    }

    public RunnableC786210Um0(CpuMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.a = monitor;
    }
}
