package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0dxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074800dxz {
    public static final <T> Reference<T> LIZLLL(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return new WeakReference(t2);
    }

    public static final String LIZIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String hexString = Integer.toHexString(obj.hashCode());
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    public static final Object LIZJ(Function0 function0, KProperty property) {
        Intrinsics.checkNotNullParameter(function0, "<this>");
        Intrinsics.checkNotNullParameter(property, "property");
        return function0.invoke();
    }

    public static final boolean LIZ(List<? extends Object> list, List<? extends Object> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }
}
