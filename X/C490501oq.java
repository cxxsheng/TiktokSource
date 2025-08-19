package X;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.01oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C490501oq {
    public long LIZ;
    public List<Pair<Long, Long>> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public final boolean LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        for (Object obj : this.LIZIZ) {
            Pair pair = (Pair) obj;
            if (jCurrentTimeMillis >= ((Number) pair.getFirst()).longValue() && jCurrentTimeMillis <= ((Number) pair.getSecond()).longValue()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}
