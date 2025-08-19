package X;

import androidx.compose.runtime.ActualAndroid_androidKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0FOF, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FOF<T> {
    public final AtomicReference<C0FOG> LIZ = new AtomicReference<>(C0FOH.LIZ);
    public final Object LIZIZ = new Object();
    public T LIZJ;

    public final T LIZ() {
        if (ThreadMethodProxy.currentThread().getId() == ActualAndroid_androidKt.LIZIZ) {
            return this.LIZJ;
        }
        C0FOG c0fog = this.LIZ.get();
        int iLIZ = c0fog.LIZ(ThreadMethodProxy.currentThread().getId());
        if (iLIZ >= 0) {
            return (T) c0fog.LIZJ[iLIZ];
        }
        return null;
    }

    public final void LIZIZ(T t2) {
        long id = ThreadMethodProxy.currentThread().getId();
        if (id == ActualAndroid_androidKt.LIZIZ) {
            this.LIZJ = t2;
            return;
        }
        synchronized (this.LIZIZ) {
            C0FOG c0fog = this.LIZ.get();
            int iLIZ = c0fog.LIZ(id);
            if (iLIZ < 0) {
                this.LIZ.set(c0fog.LIZIZ(id, t2));
            } else {
                c0fog.LIZJ[iLIZ] = t2;
            }
        }
    }
}
