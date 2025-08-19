package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228140hxJ {
    public static Class LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Class<?>[] declaredClasses = clazz.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "clazz.declaredClasses");
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls : declaredClasses) {
            if (cls.getAnnotation(XBridgeParamModel.class) != null) {
                arrayList.add(cls);
            }
        }
        if (arrayList.isEmpty()) {
            Class<?>[] declaredClasses2 = clazz.getSuperclass().getDeclaredClasses();
            Intrinsics.checkNotNullExpressionValue(declaredClasses2, "clazz.superclass.declaredClasses");
            arrayList = new ArrayList();
            for (Class<?> cls2 : declaredClasses2) {
                if (cls2.getAnnotation(XBridgeParamModel.class) != null) {
                    arrayList.add(cls2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) arrayList);
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.xbridge.model.idl.XBaseParamModel>");
        return (Class) objFirst;
    }
}
