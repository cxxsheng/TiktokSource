package X;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qFJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546820qFJ extends C1546760qFD {
    public final long LJ(List<Pair<String, String>> stageList) {
        long j;
        Intrinsics.checkNotNullParameter(stageList, "stageList");
        long j2 = 0;
        for (Pair<String, String> pair : stageList) {
            long jLIZIZ = LIZIZ(pair.getFirst());
            long jLIZIZ2 = LIZIZ(pair.getSecond());
            if (jLIZIZ != -1 && jLIZIZ2 != -1) {
                j = jLIZIZ2 - jLIZIZ;
            } else {
                j = 0;
            }
            j2 += j;
        }
        return j2 / 1000000;
    }
}
