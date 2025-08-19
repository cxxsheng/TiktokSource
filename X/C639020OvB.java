package X;

import kotlin.Pair;
import kotlin.Triple;

/* renamed from: X.0OvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639020OvB {
    public static final /* synthetic */ int LIZ = 0;

    public static Triple LIZIZ() {
        return new Triple(0L, Boolean.FALSE, null);
    }

    public static Pair LIZ(Long l) {
        boolean z;
        Triple tripleLIZIZ = LIZIZ();
        if (l == null) {
            return new Pair(tripleLIZIZ.getSecond(), tripleLIZIZ.getThird());
        }
        if (((Boolean) tripleLIZIZ.getSecond()).booleanValue() && ((Number) tripleLIZIZ.getFirst()).longValue() == l.longValue()) {
            z = true;
        } else {
            z = false;
        }
        return new Pair(Boolean.valueOf(z), tripleLIZIZ.getThird());
    }
}
