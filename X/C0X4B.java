package X;

import com.lynx.react.bridge.ReadableArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X4B, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X4B {
    public static final List<String> LIZ(ReadableArray readableArray, String[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (readableArray != null && readableArray.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = readableArray.asArrayList().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof String) && ArraysKt___ArraysKt.contains(array, next)) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
