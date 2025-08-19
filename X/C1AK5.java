package X;

import androidx.arch.core.executor.ArchTaskExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1AK5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AK5<T> extends C1AK2<T> {
    public final void LJFF(T t2, final boolean z) {
        boolean z2;
        synchronized (this.LIZ) {
            if (this.LJFF == C1AK2.LJIIIZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.LJFF = t2;
        }
        if (z2) {
            ArchTaskExecutor.getInstance().postToMainThread(new Runnable() { // from class: X.1AK6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj;
                    synchronized (this.LIZ) {
                        obj = this.LJFF;
                        this.LJFF = C1AK2.LJIIIZ;
                    }
                    C1AK2 c1ak2 = this;
                    boolean z3 = z;
                    c1ak2.getClass();
                    C1AK2.LIZ("setValue");
                    c1ak2.LJI++;
                    c1ak2.LJ = obj;
                    c1ak2.LIZJ(null, z3);
                }
            });
        }
    }
}
