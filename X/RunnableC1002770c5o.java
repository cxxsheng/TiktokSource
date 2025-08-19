package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;

/* renamed from: X.0c5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1002770c5o implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1002760c5n a;

    public RunnableC1002770c5o(C1002760c5n c1002760c5n) {
        this.a = c1002760c5n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis;
        Integer numValueOf;
        C1002780c5p c1002780c5p = (C1002780c5p) ((LinkedList) this.a.d).poll();
        boolean z = true;
        if (c1002780c5p != null) {
            Long l = c1002780c5p.LIZIZ;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyDispatch:  ");
            sb.append(jCurrentTimeMillis);
            sb.append("  ");
            Long l2 = c1002780c5p.LIZIZ;
            if (l2 == null || l2.longValue() != jCurrentTimeMillis) {
                z = false;
            }
            sb.append(z);
            sb.append(' ');
            InterfaceC1002810c5s interfaceC1002810c5s = c1002780c5p.LIZ;
            if (interfaceC1002810c5s != null) {
                numValueOf = Integer.valueOf(interfaceC1002810c5s.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            InterfaceC1002810c5s interfaceC1002810c5s2 = c1002780c5p.LIZ;
            if (interfaceC1002810c5s2 != null) {
                interfaceC1002810c5s2.LIZIZ(jCurrentTimeMillis);
                return;
            }
            return;
        }
        this.a.g = true;
    }
}
