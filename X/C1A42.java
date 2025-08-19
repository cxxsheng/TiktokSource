package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ecg_engine.api.context.StrictContextStorage;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.Reference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;

/* renamed from: X.1A42, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A42 extends C1A4D<C1A49, StrictContextStorage.CallerStackTrace> {
    public CallbackRunnable _d_p;
    public final ConcurrentHashMap<C601902Gg<C1A49>, StrictContextStorage.CallerStackTrace> c;

    @Override // X.C1A4A, java.lang.Runnable
    public final void run() throws InterruptedException {
        StrictContextStorage.CallerStackTrace callerStackTraceRemove;
        while (!Thread.interrupted()) {
            try {
                Reference<? extends C1A49> referenceRemove = remove();
                if (referenceRemove != null && (callerStackTraceRemove = this.c.remove(referenceRemove)) != null && !callerStackTraceRemove.closed) {
                    StrictContextStorage.c.log(Level.SEVERE, "Scope garbage collected before being closed.", (Throwable) StrictContextStorage.LIZ(callerStackTraceRemove));
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.ecg_engine.api.con5.StrictContextStorage$PendingScopes", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                return;
            }
        }
    }

    public C1A42(final ConcurrentHashMap<C601902Gg<C1A49>, StrictContextStorage.CallerStackTrace> concurrentHashMap) {
        new C1A4A<K, V, C1A4F<K>>(concurrentHashMap) { // from class: X.1A4D
            public CallbackRunnable _d_p;
            public final TransmitThread b = null;

            static {
                new ThreadLocal<C1A4F<?>>() { // from class: X.1A4E
                    /* JADX WARN: Type inference failed for: r0v0, types: [X.1A4F, X.1A4F<?>] */
                    @Override // java.lang.ThreadLocal
                    public final C1A4F<?> initialValue() {
                        return new Object() { // from class: X.1A4F
                            public final int hashCode() {
                                return 0;
                            }

                            public final boolean equals(Object obj) {
                                if (obj instanceof C1A4F) {
                                    obj.getClass();
                                    return true;
                                }
                                if (((Reference) obj).get() == null) {
                                    return true;
                                }
                                return false;
                            }
                        };
                    }
                };
                new AtomicLong();
            }
        };
        this.c = concurrentHashMap;
        TransmitThread transmitThread = new TransmitThread(this);
        ThreadMethodProxy.setName(transmitThread, "weak-ref-cleaner-strictcontextstorage");
        ThreadMethodProxy.setPriority(transmitThread, 1);
        transmitThread.setDaemon(true);
        ThreadMethodProxy.start(transmitThread);
    }
}
