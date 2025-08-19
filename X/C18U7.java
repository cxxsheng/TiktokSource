package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18U7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18U7 {
    public final HashMap<String, Long> LIZ = new HashMap<>();
    public final HashMap<String, Long> LIZIZ = new HashMap<>();
    public boolean LIZJ;

    public final void LIZ(long j, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LIZJ && this.LIZ.get(event) == null) {
            this.LIZ.put(event, Long.valueOf(j));
        }
    }

    public final void LIZJ(long j, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZJ || this.LIZIZ.get(event) != null) {
            return;
        }
        Long l = this.LIZ.get(event);
        if (l == null) {
            this.LIZIZ.put(event, 0L);
        } else {
            this.LIZIZ.put(event, Long.valueOf(j - l.longValue()));
        }
    }
}
