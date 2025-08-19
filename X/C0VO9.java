package X;

import Y.ACallableS406S0100000_19;
import Y.AContinuationS267S0000000_19;
import Y.AContinuationS668S0100000_19;
import bolts.Task;

/* renamed from: X.0VO9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VO9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Runnable runnable) {
        LIZIZ(runnable, "BoltsUtils");
    }

    public static void LIZJ(Runnable runnable) {
        Task.call(new ACallableS406S0100000_19(runnable, "BoltsUtils", 53), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS267S0000000_19("BoltsUtils", 4));
    }

    public static void LIZLLL(Runnable runnable) {
        Task.delay(500L).continueWithTask(new AContinuationS668S0100000_19(runnable, 35), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS267S0000000_19(3));
    }

    public static boolean LJ(Task task) {
        if (task != null && !task.isFaulted() && !task.isCancelled() && task.getResult() != null) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Runnable runnable, String str) {
        Task.callInBackground(new ACallableS406S0100000_19(runnable, str, 54)).continueWith(new AContinuationS267S0000000_19(str, 5));
    }
}
