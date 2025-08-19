package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXC {
    public static final C0EWV LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        C0EWV c0ewv = (C0EWV) list.get(i);
        if (c0ewv instanceof C0EXB) {
            return ((C0EXB) c0ewv).LIZJ;
        }
        return c0ewv;
    }

    public static final C0EWV LIZIZ(List<? extends C0EWV> list, int i, String... name) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        for (C0EWV c0ewv : list) {
            if (c0ewv instanceof C0EXB) {
                for (String str : name) {
                    if (Intrinsics.areEqual(((C0EXB) c0ewv).LIZIZ, str)) {
                        return ((C0EXB) c0ewv).LIZJ;
                    }
                }
            }
        }
        C0EWV c0ewv2 = (C0EWV) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (c0ewv2 instanceof C0EXB) {
            return ((C0EXB) c0ewv2).LIZJ;
        }
        return c0ewv2;
    }
}
