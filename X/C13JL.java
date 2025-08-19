package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Future;

/* renamed from: X.13JL, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C13JH a;

    public C13JL(C13JH c13jh) {
        this.a = c13jh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C13JH c13jh = this.a;
        c13jh.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<C13JR> it = c13jh.LIZIZ.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            C13JR next = it.next();
            boolean zLIZ = next.LIZ.LIZ();
            Future<?> future = next.LIZIZ;
            if (future == null || future.isDone() || future.isCancelled() || zLIZ) {
                arrayList.add(next);
            }
        }
        c13jh.LIZIZ.removeAll(arrayList);
        if (this.a.LIZIZ.isEmpty()) {
            C13JH c13jh2 = this.a;
            C13JI c13jiPoll = c13jh2.LIZ.poll();
            while (c13jiPoll != null && c13jiPoll.LIZ()) {
                c13jiPoll = c13jh2.LIZ.poll();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findOnWaitTask task:");
            if (c13jiPoll != null) {
                z = true;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            if (c13jiPoll != null) {
                this.a.LIZ(c13jiPoll);
            }
        }
    }
}
