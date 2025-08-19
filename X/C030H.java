package X;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030H, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030H {
    public static Collection LIZ(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Pair pair : pairs) {
            Intrinsics.checkNotNullParameter(pair, "pair");
            linkedHashSet.add(new C809502zC((String) pair.getFirst(), (C036U) pair.getSecond()));
            linkedHashSet2.add(pair.getFirst());
        }
        return linkedHashSet;
    }
}
