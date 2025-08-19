package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764950Tso {
    public final ArrayList<C756210Tei> LIZ;

    public C764950Tso(ArrayList<C756210Tei> stageOrder) {
        Intrinsics.checkNotNullParameter(stageOrder, "stageOrder");
        this.LIZ = stageOrder;
    }

    public final Integer LIZ(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Iterator<C756210Tei> it = this.LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            C756210Tei next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(next.LIZ, tag)) {
                return Integer.valueOf(i);
            }
            i = i2;
        }
        return null;
    }
}
