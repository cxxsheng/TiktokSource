package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12f8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19852312f8 {
    public static final C19852312f8 LJII = new C19852312f8();
    public TransmitHandler LIZIZ;
    public final long LIZJ;
    public final PthreadHandlerThreadV2 LIZ = new PthreadHandlerThreadV2("QLooperMonitor");
    public boolean LIZLLL = false;
    public final RunnableC19852512fA LJ = new Runnable() { // from class: X.12fA
        public CallbackRunnable _d_p;
        public long a;

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (C19852612fB.LIZ) {
            }
        }
    };
    public final Map<Long, C1278240jG7> LJFF = new ConcurrentHashMap();
    public final RunnableC19852412f9 LJI = new Runnable() { // from class: X.12f9
        public CallbackRunnable _d_p;
        public long a;

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (C19852612fB.LIZ) {
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12fA] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.12f9] */
    public C19852312f8() {
        this.LIZJ = 4000L;
        Intrinsics.checkNotNull(C1672760tWR.LIZIZ());
        this.LIZJ = (long) (r0.LIZ() * 0.8d);
    }
}
