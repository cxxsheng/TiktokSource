package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: X.1Du3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274761Du3 {
    public final void finalize() {
        Runnable[] runnableArr;
        ArrayList<Runnable> arrayList = C2274781Du5.LIZIZ;
        synchronized (arrayList) {
            runnableArr = (Runnable[]) arrayList.toArray(C2274781Du5.LIZJ);
            C2274781Du5.LIZJ = runnableArr;
        }
        for (Runnable runnable : runnableArr) {
            if (runnable != null) {
                runnable.run();
            }
        }
        if (!C2274781Du5.LIZIZ.isEmpty()) {
            C2274781Du5.LIZ = new WeakReference<>(new C2274761Du3());
        }
    }
}
