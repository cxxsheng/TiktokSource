package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1H2W, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2W implements Runnable, Comparable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final C1892840zFP b;
    public final long c = SystemClock.uptimeMillis();
    public Thread d;

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            this.d = ThreadMethodProxy.currentThread();
            if ((this.a instanceof FutureTask) && (ThreadPoolHelper.getThreadPoolMonitor().LJII() || ThreadPoolHelper.getThreadPoolMonitor().LIZLLL())) {
                obj = (Callable) C1278500jGX.LIZ(this.a);
            } else {
                obj = null;
            }
            C1H2V c1h2v = C2355411H2a.LIZ;
            c1h2v.getClass();
            if (ThreadPoolHelper.getThreadPoolMonitor().LJI()) {
                c1h2v.LIZJ.lock();
                try {
                    ((WeakHashMap) c1h2v.LIZIZ).put(this, c1h2v.LIZ);
                } finally {
                    c1h2v.LIZJ.unlock();
                }
            }
            final long j = jUptimeMillis - this.c;
            if (j >= ThreadPoolHelper.getConfig().LIZLLL && ThreadPoolHelper.getThreadPoolMonitor().LJII()) {
                if (obj != null) {
                    obj2 = obj;
                } else {
                    obj2 = this.a;
                }
                final String strName = this.b.c.name();
                final int poolSize = this.b.getPoolSize();
                final int size = this.b.getQueue().size();
                final WeakReference weakReference = new WeakReference(obj2);
                C1H2V.LIZLLL.execute(new Runnable() { // from class: X.1H2X
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZ = C1H2V.LIZ(weakReference, strName, poolSize, size, j);
                        if (jSONObjectLIZ != null) {
                            ThreadPoolHelper.getThreadPoolMonitor().LIZ(jSONObjectLIZ);
                        }
                    }
                });
            }
            this.a.run();
            final long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis2 >= ThreadPoolHelper.getConfig().LJ && ThreadPoolHelper.getThreadPoolMonitor().LIZLLL()) {
                if (obj == null) {
                    obj = this.a;
                }
                final String strName2 = this.b.c.name();
                final int poolSize2 = this.b.getPoolSize();
                final int size2 = this.b.getQueue().size();
                final WeakReference weakReference2 = new WeakReference(obj);
                C1H2V.LIZLLL.execute(new Runnable() { // from class: X.1H2Y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZ = C1H2V.LIZ(weakReference2, strName2, poolSize2, size2, jUptimeMillis2);
                        if (jSONObjectLIZ != null) {
                            ThreadPoolHelper.getThreadPoolMonitor().LJIIIZ(jSONObjectLIZ);
                        }
                    }
                });
            }
            c1h2v.LIZIZ(this);
        } catch (Throwable th) {
            C2355411H2a.LIZ.LIZIZ(this);
            throw th;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Runnable runnable = this.a;
        if ((runnable instanceof Comparable) && (obj instanceof C1H2W)) {
            return ((Comparable) runnable).compareTo(((C1H2W) obj).a);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1H2W) && this.a.equals(((C1H2W) obj).a)) {
            return true;
        }
        return false;
    }

    public C1H2W(C1892840zFP c1892840zFP, Runnable runnable) {
        this.a = runnable;
        this.b = c1892840zFP;
    }
}
