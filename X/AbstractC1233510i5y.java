package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1233510i5y {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public abstract boolean LIZIZ(List<String> list, List<String> list2);

    public static List LIZ(Object obj) {
        if (obj instanceof C1233670i6E) {
            ArrayList arrayList = new ArrayList();
            C1233670i6E c1233670i6E = (C1233670i6E) obj;
            for (C1233470i5u c1233470i5u = c1233670i6E.LIZ; c1233470i5u != null; c1233470i5u = c1233470i5u.LJ) {
                arrayList.add(c1233470i5u.LIZ());
                if (Intrinsics.areEqual(c1233470i5u, c1233670i6E.LIZIZ)) {
                    return arrayList;
                }
            }
            return arrayList;
        }
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj instanceof String) {
            return CollectionsKt__CollectionsJVMKt.listOf(obj);
        }
        return null;
    }
}
