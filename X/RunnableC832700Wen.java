package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0Wen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC832700Wen implements Runnable {
    public static final /* synthetic */ int a = 0;
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Fragment fragment;
        WeakReference<Fragment> weakReference = C832690Wem.LIZLLL;
        if (weakReference != null && (fragment = weakReference.get()) != null && fragment.isResumed()) {
            C832690Wem.LIZ.getClass();
            C832690Wem.LIZIZ.post(new RunnableC832680Wel(fragment));
        }
    }
}
