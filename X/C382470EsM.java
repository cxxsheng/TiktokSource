package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0EsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382470EsM {
    public static final String LIZIZ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            return list.get(Random.Default.nextInt(list.size()));
        }
        return "";
    }

    public static final <T> boolean LIZ(List<? extends T> list, List<? extends T> list2) {
        if (Intrinsics.areEqual(list, list2)) {
            return false;
        }
        if (list == null || list2 == null) {
            return true;
        }
        if (list.isEmpty() && list2.isEmpty()) {
            return false;
        }
        if (list.size() != list2.size()) {
            return true;
        }
        int i = 0;
        for (T t2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (t2 != null && !t2.equals(list2.get(i))) {
                return true;
            }
            i = i2;
        }
        return false;
    }
}
