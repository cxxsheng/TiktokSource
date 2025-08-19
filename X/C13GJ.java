package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13GJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GJ {
    public volatile long LIZ = -1;
    public volatile long LIZIZ = -1;
    public final List<Long> LIZJ = new ArrayList();

    public final void LIZ(C13FN config, long j) {
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this.LIZJ) {
            if (((ArrayList) this.LIZJ).size() >= config.LIZLLL()) {
                ((ArrayList) this.LIZJ).remove(0);
            }
            ((ArrayList) this.LIZJ).add(Long.valueOf(j));
        }
    }
}
