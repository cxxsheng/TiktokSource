package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20528215Ef {
    public abstract <T> T LIZ();

    public abstract List<String> LIZIZ();

    public final int hashCode() {
        String str;
        List<String> listLIZIZ = LIZIZ();
        if (listLIZIZ != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        Object objFirstOrNull;
        if (obj != null && (obj instanceof AbstractC20528215Ef)) {
            List<String> listLIZIZ = LIZIZ();
            Object objFirstOrNull2 = null;
            if (listLIZIZ != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLIZIZ);
            } else {
                objFirstOrNull = null;
            }
            List<String> listLIZIZ2 = ((AbstractC20528215Ef) obj).LIZIZ();
            if (listLIZIZ2 != null) {
                objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLIZIZ2);
            }
            return Intrinsics.areEqual(objFirstOrNull, objFirstOrNull2);
        }
        return false;
    }
}
