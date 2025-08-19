package X;

import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.JobDisperser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.03Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC899803Wv implements Runnable {
    public static final RunnableC899803Wv a = new RunnableC899803Wv();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        JobDisperser.LIZJ = false;
        Iterator<Map.Entry<View, Function0<Unit>>> it = JobDisperser.LIZIZ.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<View, Function0<Unit>> next = it.next();
            if (next.getKey().isAttachedToWindow()) {
                next.getValue().invoke();
                it.remove();
                break;
            }
        }
        if ((!JobDisperser.LIZIZ.isEmpty()) && !JobDisperser.LIZJ) {
            JobDisperser.LIZJ = true;
            JobDisperser.LIZ.post(a);
        }
    }
}
