package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0qij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1565060qij implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1554520qRj a;

    public RunnableC1565060qij(C1554520qRj c1554520qRj) {
        this.a = c1554520qRj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<InterfaceC1565080qil> list = C1565020qif.LIZIZ;
        C1554520qRj c1554520qRj = this.a;
        Iterator<InterfaceC1565080qil> it = list.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1554520qRj);
        }
    }
}
