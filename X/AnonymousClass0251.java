package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0251, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0251 {
    public static final boolean LIZ(List<String> path, List<String> pattern) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (pattern.isEmpty()) {
            return path.isEmpty();
        }
        if (path.isEmpty()) {
            if (pattern.isEmpty()) {
                return true;
            }
            if (!(pattern instanceof Collection) || !pattern.isEmpty()) {
                Iterator<T> it = pattern.iterator();
                while (it.hasNext()) {
                    if (!Intrinsics.areEqual(it.next(), "**")) {
                        return false;
                    }
                }
            }
            return true;
        }
        Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) path);
        Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) pattern);
        if (Intrinsics.areEqual(objFirst2, "*")) {
            return LIZ(path.subList(1, path.size()), pattern.subList(1, pattern.size()));
        }
        if (Intrinsics.areEqual(objFirst2, "**")) {
            if (!LIZ(path.subList(1, path.size()), pattern) && !LIZ(path, pattern.subList(1, pattern.size()))) {
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(objFirst2, objFirst) || !LIZ(path.subList(1, path.size()), pattern.subList(1, pattern.size()))) {
            return false;
        }
        return true;
    }
}
