package X;

import android.os.Trace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentQueueCombineExp;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentQueueDurationExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087W, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087W {
    public long LIZJ;
    public long LIZLLL;
    public final boolean LJFF;
    public final long LJI;
    public final Queue<Runnable> LIZ = new LinkedList();
    public final C087X LIZIZ = new Runnable() { // from class: X.087X
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C087W c087w = this.a;
            c087w.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c087w.LIZJ == 0) {
                c087w.LIZJ = jCurrentTimeMillis;
            }
            long j = jCurrentTimeMillis - c087w.LIZJ;
            c087w.LIZJ = jCurrentTimeMillis;
            long j2 = c087w.LJ;
            long j3 = j2 - j;
            if (j3 < 0) {
                j2 = 0;
            } else if (j3 <= j2) {
                j2 = j3;
            }
            c087w.LIZLLL = j2;
            Trace.beginSection("SequencePoster:callback");
            if (c087w.LJFF) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long jCurrentTimeMillis3 = 0;
                while (true) {
                    if (!(!c087w.LIZ.isEmpty())) {
                        break;
                    }
                    Runnable runnable = (Runnable) ((LinkedList) c087w.LIZ).poll();
                    if (runnable != null) {
                        runnable.run();
                    }
                    jCurrentTimeMillis3 += System.currentTimeMillis() - jCurrentTimeMillis2;
                    if (jCurrentTimeMillis3 >= c087w.LJI) {
                        C087X action = c087w.LIZIZ;
                        Intrinsics.checkNotNullParameter(action, "action");
                        ThreadUtils.runOnUiThread(action);
                        break;
                    }
                }
                c087w.LIZJ = 0L;
                c087w.LIZLLL = 0L;
            } else if (!c087w.LIZ.isEmpty()) {
                Runnable runnable2 = (Runnable) ((LinkedList) c087w.LIZ).poll();
                if (runnable2 != null) {
                    runnable2.run();
                }
                C087X action2 = c087w.LIZIZ;
                long j4 = c087w.LIZLLL;
                Intrinsics.checkNotNullParameter(action2, "action");
                ThreadUtils.LIZJ(j4, action2);
            } else {
                c087w.LIZJ = 0L;
                c087w.LIZLLL = 0L;
            }
            Trace.endSection();
        }
    };
    public long LJ = ((Number) FeedComponentQueueDurationExp.LIZ.getValue()).longValue();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.087X] */
    public C087W() {
        this.LJFF = ((Number) FeedComponentQueueCombineExp.LIZ.getValue()).intValue() == 1;
        this.LJI = 16L;
    }
}
