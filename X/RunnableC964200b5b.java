package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0b5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC964200b5b implements Runnable {
    public static final RunnableC964200b5b a = new RunnableC964200b5b();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        WeakReference<Activity> weakReference = C964210b5c.LIZJ;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            C964210b5c.LIZ.LIZIZ(activity);
        }
    }
}
