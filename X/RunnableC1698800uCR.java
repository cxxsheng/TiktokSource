package X;

import com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.0uCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1698800uCR implements Runnable {
    public static final RunnableC1698800uCR a = new RunnableC1698800uCR();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<AbstractC1698820uCT> it = PlayletBootSchedule.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        PlayletBootSchedule.LIZIZ.clear();
    }
}
