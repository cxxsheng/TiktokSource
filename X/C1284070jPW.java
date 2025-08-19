package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0jPW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284070jPW<T> {
    public final int LIZ;
    public final ConcurrentLinkedQueue<T> LIZIZ = new ConcurrentLinkedQueue<>();
    public InterfaceC1284090jPY<T> LIZJ;

    public final boolean LIZ() {
        return this.LIZIZ.isEmpty();
    }

    public final T LIZIZ() {
        return this.LIZIZ.poll();
    }

    public C1284070jPW(int i) {
        this.LIZ = i;
    }

    public final void LIZJ(T t2) {
        this.LIZIZ.add(t2);
        if (this.LIZIZ.size() > this.LIZ) {
            T tPoll = this.LIZIZ.poll();
            InterfaceC1284090jPY<T> interfaceC1284090jPY = this.LIZJ;
            if (interfaceC1284090jPY != null) {
                interfaceC1284090jPY.getClass();
                if (C1284060jPV.LJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("evicted Monitorable ");
                    sb.append(tPoll);
                    C1284320jPv.LIZIZ("APM-CommonEvent", StringBuilderCache.release(sb));
                }
            }
        }
    }
}
