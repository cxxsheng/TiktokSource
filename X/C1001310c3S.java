package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001310c3S {
    public static boolean LIZJ(IPreloadDelegate iPreloadDelegate) {
        if (iPreloadDelegate.getState() == IPreloadDelegate.State.PRE_LOAD) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(IPreloadDelegate iPreloadDelegate, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        synchronized (iPreloadDelegate) {
            if (iPreloadDelegate.LJIIJJI()) {
                List<Runnable> listLJIIZILJ = iPreloadDelegate.LJIIZILJ();
                if (listLJIIZILJ != null) {
                    listLJIIZILJ.add(runnable);
                }
            } else {
                runnable.run();
            }
        }
    }

    public static void LIZ(IPreloadDelegate iPreloadDelegate, IPreloadDelegate.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        synchronized (iPreloadDelegate) {
            if (iPreloadDelegate.getState() == IPreloadDelegate.State.PRE_LOAD && state == IPreloadDelegate.State.NORMAL_LOAD) {
                List<Runnable> listLJIIZILJ = iPreloadDelegate.LJIIZILJ();
                if (listLJIIZILJ != null) {
                    Iterator<T> it = listLJIIZILJ.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
                List<Runnable> listLJIIZILJ2 = iPreloadDelegate.LJIIZILJ();
                if (listLJIIZILJ2 != null) {
                    listLJIIZILJ2.clear();
                }
            }
            iPreloadDelegate.LJII(state);
        }
    }
}
