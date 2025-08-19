package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593020N7p {
    public final List<Runnable> LIZ = new ArrayList();
    public boolean LIZIZ;

    public final void LIZ(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.LIZIZ) {
            task.run();
        } else {
            ((ArrayList) this.LIZ).add(task);
        }
    }
}
