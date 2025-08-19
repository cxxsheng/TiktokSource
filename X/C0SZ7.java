package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZ7, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SZ7 {
    public abstract List<String> LIZ();

    public static boolean LIZIZ(List list, List other) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (list.size() != other.size()) {
            return false;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(obj, other.get(i))) {
                return false;
            }
            i = i2;
        }
        return true;
    }
}
