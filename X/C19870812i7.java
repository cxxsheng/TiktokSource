package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19870812i7 {
    public static boolean LIZ(Object obj, Object obj2) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        if (obj == obj2) {
            if ((obj instanceof Collection) || (obj instanceof Map) || (obj instanceof Object[])) {
                return false;
            }
        } else {
            Boolean boolValueOf4 = null;
            if (ArraysKt___ArraysKt.filterNotNull(new Object[]{obj, obj2}).size() == 2) {
                boolValueOf = Boolean.valueOf(obj instanceof C11IB);
            } else {
                boolValueOf = null;
            }
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.jedi.model.sync.ISyncComparable<T of com.bytedance.jedi.model.sync.SynckerImpl.Companion.equals>");
                Intrinsics.checkNotNull(obj2);
                return ((C11IB) obj).LIZ();
            }
            if (ArraysKt___ArraysKt.filterNotNull(new Object[]{obj, obj2}).size() == 2) {
                boolValueOf2 = Boolean.valueOf(obj instanceof List);
            } else {
                boolValueOf2 = null;
            }
            if (Intrinsics.areEqual(boolValueOf2, bool)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list2 = (List) obj2;
                if (list.size() != list2.size()) {
                    return false;
                }
                ListIterator listIterator = list.listIterator();
                ListIterator listIterator2 = list2.listIterator();
                while (listIterator.hasNext() && listIterator2.hasNext()) {
                    if (!LIZ(listIterator.next(), listIterator2.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (ArraysKt___ArraysKt.filterNotNull(new Object[]{obj, obj2}).size() == 2) {
                boolValueOf3 = Boolean.valueOf(obj instanceof Object[]);
            } else {
                boolValueOf3 = null;
            }
            if (Intrinsics.areEqual(boolValueOf3, bool)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr = (Object[]) obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr2 = (Object[]) obj2;
                if (objArr.length != objArr2.length) {
                    return false;
                }
                Iterator it = ArrayIteratorKt.iterator(objArr);
                Iterator it2 = ArrayIteratorKt.iterator(objArr2);
                while (it.hasNext() && it2.hasNext()) {
                    if (!LIZ(it.next(), it2.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (ArraysKt___ArraysKt.filterNotNull(new Object[]{obj, obj2}).size() == 2) {
                boolValueOf4 = Boolean.valueOf(obj instanceof Map);
            }
            if (Intrinsics.areEqual(boolValueOf4, bool)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                Map map = (Map) obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                Map map2 = (Map) obj2;
                if (map.size() != map2.size()) {
                    return false;
                }
                Set setEntrySet = map.entrySet();
                if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
                    return true;
                }
                Iterator it3 = setEntrySet.iterator();
                if (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (map2.containsKey(key) && LIZ(value, map2.get(key))) {
                        return true;
                    }
                    return false;
                }
            } else {
                return Intrinsics.areEqual(obj2, obj);
            }
        }
        return true;
    }
}
