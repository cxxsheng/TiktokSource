package X;

import java.lang.reflect.Field;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530710Kks {
    public static List LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Field[] declaredFields = clazz.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(declaredFields);
        if (clazz.getSuperclass() != null) {
            Field[] declaredFields2 = clazz.getSuperclass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(mutableList, declaredFields2);
        }
        return mutableList;
    }
}
