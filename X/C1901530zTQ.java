package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901530zTQ {
    public static C1901530zTQ LIZJ;
    public final ConcurrentHashMap<Class<?>, C1901520zTP> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Class<?>> LIZIZ = new ConcurrentHashMap<>();

    public final C1901520zTP LJ(Class<?> cls) throws SecurityException {
        C1901520zTP c1901520zTP = this.LIZ.get(cls);
        if (c1901520zTP == null) {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            List listAsList = ArraysKt___ArraysJvmKt.asList(declaredFields);
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                ((AccessibleObject) it.next()).setAccessible(true);
            }
            C1901520zTP c1901520zTP2 = new C1901520zTP(listAsList);
            C1901520zTP c1901520zTPPutIfAbsent = this.LIZ.putIfAbsent(cls, c1901520zTP2);
            if (c1901520zTPPutIfAbsent != null) {
                return c1901520zTPPutIfAbsent;
            }
            return c1901520zTP2;
        }
        return c1901520zTP;
    }

    public final Field LIZLLL(Class<?> ownerClazz, Class<?> fieldClazz) {
        Intrinsics.checkNotNullParameter(ownerClazz, "ownerClazz");
        Intrinsics.checkNotNullParameter(fieldClazz, "fieldClazz");
        return (Field) CollectionsKt___CollectionsKt.firstOrNull((List) LIZ(ownerClazz, fieldClazz));
    }

    public final List<Field> LIZ(Class<?> ownerClazz, Class<?> fieldClazz) throws SecurityException {
        Intrinsics.checkNotNullParameter(ownerClazz, "ownerClazz");
        Intrinsics.checkNotNullParameter(fieldClazz, "fieldClazz");
        C1901520zTP c1901520zTPLJ = LJ(ownerClazz);
        List<Field> list = c1901520zTPLJ.LIZIZ.get(fieldClazz);
        List<Field> list2 = list;
        if (list == null) {
            List<Field> list3 = LJ(ownerClazz).LIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                if (fieldClazz.isAssignableFrom(((Field) obj).getType())) {
                    arrayList.add(obj);
                }
            }
            c1901520zTPLJ.LIZIZ.putIfAbsent(fieldClazz, arrayList);
            list2 = arrayList;
        }
        return list2;
    }

    public static void LIZJ(Object obj, Field field, Function1 func) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(func, "func");
        try {
            field.setAccessible(true);
            func.invoke(field.get(obj));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.cla7", "dosthfofie", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(Object obj, Class fieldClazz, Function1 func) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(fieldClazz, "fieldClazz");
        Intrinsics.checkNotNullParameter(func, "func");
        Class<?> ownerClazz = obj.getClass();
        do {
            Intrinsics.checkNotNullParameter(ownerClazz, "ownerClazz");
            Iterator<T> it = LIZ(ownerClazz, fieldClazz).iterator();
            while (it.hasNext()) {
                LIZJ(obj, (Field) it.next(), func);
            }
            ownerClazz = ownerClazz.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(ownerClazz, "getSuperclass(...)");
        } while (!Intrinsics.areEqual(ownerClazz, Object.class));
    }
}
