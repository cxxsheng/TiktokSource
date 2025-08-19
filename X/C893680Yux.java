package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893680Yux {
    public final HashMap<String, Long> LIZ = new HashMap<>();

    public final void LIZIZ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        C1186340grt.LIZIZ(label);
        if (this.LIZ.containsKey(label)) {
            return;
        }
        this.LIZ.put(label, Long.valueOf(System.currentTimeMillis()));
    }

    public final Long LIZ(String startLabel, String endLabel) {
        Intrinsics.checkNotNullParameter(startLabel, "startLabel");
        Intrinsics.checkNotNullParameter(endLabel, "endLabel");
        Long l = this.LIZ.get(startLabel);
        if (l != null) {
            long jLongValue = l.longValue();
            Long l2 = this.LIZ.get(endLabel);
            if (l2 != null) {
                return Long.valueOf(l2.longValue() - jLongValue);
            }
            return null;
        }
        return null;
    }
}
