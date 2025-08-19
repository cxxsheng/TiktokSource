package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228130hxI {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static Class LIZ(Class clazz) {
        Class<?>[] declaredClasses;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Class<?>[] declaredClasses2 = clazz.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses2, "clazz.declaredClasses");
        ?? arrayList = new ArrayList();
        for (Class<?> cls : declaredClasses2) {
            if (cls.getAnnotation(XBridgeParamModel.class) != null) {
                arrayList.add(cls);
            }
        }
        if (arrayList.isEmpty()) {
            Class superclass = clazz.getSuperclass();
            if (superclass != null && (declaredClasses = superclass.getDeclaredClasses()) != null) {
                arrayList = new ArrayList();
                for (Class<?> cls2 : declaredClasses) {
                    if (cls2.getAnnotation(XBridgeParamModel.class) != null) {
                        arrayList.add(cls2);
                    }
                }
            } else {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) arrayList);
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel>");
        return (Class) objFirst;
    }
}
