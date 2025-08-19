package X;

import android.os.SystemClock;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LVX {
    public final HashMap<C0LVW, C0LVY> LIZ = new HashMap<>();
    public Function0<Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0LVW, java.lang.Object] */
    public final synchronized C0LVW LIZ() {
        ?? r3;
        r3 = new Object() { // from class: X.0LVW
        };
        this.LIZ.put(r3, new C0LVY(SystemClock.elapsedRealtime()));
        return r3;
    }

    public final synchronized long LIZIZ(C0LVW taskToken) {
        long jElapsedRealtime;
        Intrinsics.checkNotNullParameter(taskToken, "taskToken");
        C0LVY c0lvy = this.LIZ.get(taskToken);
        if (c0lvy != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - c0lvy.LIZ;
        } else {
            jElapsedRealtime = 0;
        }
        return jElapsedRealtime;
    }

    public final synchronized void LIZJ(Function0<Unit> onAllTaskDone) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onAllTaskDone, "onAllTaskDone");
        this.LIZIZ = onAllTaskDone;
        if (this.LIZ.isEmpty() && (function0 = this.LIZIZ) != null) {
            function0.invoke();
        }
    }
}
