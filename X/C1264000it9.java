package X;

import com.bytedance.crash.monitor.EventMonitor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0it9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264000it9 {
    public static final ConcurrentHashMap<EventMonitor, ConcurrentLinkedQueue<C1263620isX>> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<EventMonitor, ConcurrentLinkedQueue<C1263620isX>> LJ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<C1264000it9> LJFF = new CopyOnWriteArrayList<>();
    public static final AtomicInteger LJI = new AtomicInteger(0);
    public static final AtomicInteger LJII = new AtomicInteger(0);
    public static volatile boolean LJIIIIZZ = false;
    public C2048007tT LIZ;
    public final ConcurrentLinkedQueue<C1263620isX> LIZIZ;
    public final ConcurrentLinkedQueue<C1263620isX> LIZJ;

    public C1264000it9(EventMonitor eventMonitor) {
        ConcurrentLinkedQueue<C1263620isX> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.LIZIZ = concurrentLinkedQueue;
        LIZLLL.put(eventMonitor, concurrentLinkedQueue);
        this.LIZJ = new ConcurrentLinkedQueue<>();
        LJ.put(eventMonitor, concurrentLinkedQueue);
        LJFF.add(this);
        RunnableC1263990it8 runnableC1263990it8 = RunnableC1263990it8.b;
        if (!runnableC1263990it8.a) {
            runnableC1263990it8.a = true;
            LJIIIIZZ = true;
            HandlerThreadC1252510iac.removeCallbacks(runnableC1263990it8);
            HandlerThreadC1252510iac.postDelayed(runnableC1263990it8, 30000L);
        }
    }
}
