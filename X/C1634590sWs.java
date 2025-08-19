package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Future;

/* renamed from: X.0sWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634590sWs {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    public static <V> V LIZ(Future<V> future) {
        boolean z = false;
        V v = future;
        while (true) {
            try {
                v = (V) ((Future) v).get();
                break;
            } catch (InterruptedException unused) {
                z = true;
                v = v;
            } catch (Throwable th) {
                if (z) {
                    ThreadMethodProxy.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            ThreadMethodProxy.currentThread().interrupt();
        }
        return v;
    }
}
