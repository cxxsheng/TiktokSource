package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C622402Od {
    public static final boolean LIZIZ(Class<?> cls) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        if (!cls.isPrimitive()) {
            try {
                obj = cls.getField("TYPE").get(null);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.ut.cla22", "ispri9pac", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!((Class) obj).isPrimitive()) {
                if (!Intrinsics.areEqual(cls, String.class)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final List<Field> LIZ(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && !Intrinsics.areEqual(cls, Object.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, declaredFields);
            cls = cls.getSuperclass();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Field field = (Field) next;
            if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers())) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
