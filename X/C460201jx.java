package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C460201jx {
    public static final List LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= list.size()) {
            i = list.size();
        }
        if (i <= 0) {
            return new ArrayList();
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) list.subList(0, i));
    }
}
