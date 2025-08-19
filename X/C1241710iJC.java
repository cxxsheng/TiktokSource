package X;

import bolts.Task;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0iJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241710iJC {
    public static volatile boolean LIZ;
    public static C1241720iJD<Double> LIZIZ;
    public static C1241720iJD<String> LIZJ;
    public static C1241720iJD<Integer> LIZLLL;
    public static C1241720iJD<Integer> LJ;
    public static Task<Boolean> LJFF;

    @JvmStatic
    public static final void LIZ(C1241720iJD c1241720iJD) {
        Task<Boolean> task;
        if ((c1241720iJD == null || !c1241720iJD.LIZIZ) && (task = LJFF) != null) {
            if (task.isCompleted()) {
                task.getResult();
            } else {
                if (!task.waitForCompletion(200L, TimeUnit.MILLISECONDS)) {
                    return;
                }
                task.getResult();
            }
        }
    }
}
