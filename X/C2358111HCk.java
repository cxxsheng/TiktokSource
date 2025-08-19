package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358111HCk {
    public static final Map<Class<? extends Object>, C2358101HCj<C2358171HCq>> LIZ = new LinkedHashMap();

    public static C2358101HCj LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C2358101HCj c2358101HCj = (C2358101HCj) ((LinkedHashMap) LIZ).get(clazz);
        if (c2358101HCj != null) {
            return c2358101HCj;
        }
        Serialized serialized = (Serialized) clazz.getAnnotation(Serialized.class);
        Field[] declaredFields = clazz.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "clazz.declaredFields");
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(Serialized.class)) {
                arrayList.add(field);
            }
        }
        C2358101HCj<C2358171HCq> c2358101HCj2 = new C2358101HCj<>(new C2358171HCq(serialized, new C2358131HCm(null, clazz)), null);
        LIZIZ(c2358101HCj2, arrayList);
        LIZ.put(clazz, c2358101HCj2);
        return c2358101HCj2;
    }

    public static void LIZIZ(C2358101HCj c2358101HCj, List list) throws SecurityException {
        C2358101HCj c2358101HCj2;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Field field = (Field) it.next();
            field.setAccessible(true);
            Serialized serialized = (Serialized) field.getAnnotation(Serialized.class);
            Class<?> type = field.getType();
            Intrinsics.checkNotNullExpressionValue(type, "type");
            if (C02K4.LIZ(type)) {
                c2358101HCj2 = new C2358101HCj(new C2358171HCq(serialized, new C2358121HCl(field, type)), c2358101HCj);
            } else if (List.class.isAssignableFrom(type)) {
                Type genericType = field.getGenericType();
                if (genericType != null) {
                    Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
                    Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "(field.genericType as Pa…Type).actualTypeArguments");
                    Type memberType = (Type) ArraysKt___ArraysKt.first(actualTypeArguments);
                    Intrinsics.checkNotNullExpressionValue(memberType, "memberType");
                    c2358101HCj2 = new C2358101HCj(new C2358171HCq(serialized, new C2358141HCn(field, memberType)), c2358101HCj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                }
            } else if (Map.class.isAssignableFrom(type)) {
                Type genericType2 = field.getGenericType();
                if (genericType2 != null) {
                    Type[] typeArgs = ((ParameterizedType) genericType2).getActualTypeArguments();
                    Intrinsics.checkNotNullExpressionValue(typeArgs, "typeArgs");
                    Object objLast = ArraysKt___ArraysKt.last(typeArgs);
                    Intrinsics.checkNotNullExpressionValue(objLast, "typeArgs.last()");
                    c2358101HCj2 = new C2358101HCj(new C2358171HCq(serialized, new C2358161HCp(field, (Type) objLast)), c2358101HCj);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                }
            } else {
                Field[] declaredFields = type.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "type.declaredFields");
                ArrayList arrayList = new ArrayList();
                for (Field field2 : declaredFields) {
                    if (field2.isAnnotationPresent(Serialized.class)) {
                        arrayList.add(field2);
                    }
                }
                c2358101HCj2 = new C2358101HCj(new C2358171HCq(serialized, new C2358131HCm(field, type)), c2358101HCj);
                LIZIZ(c2358101HCj2, arrayList);
            }
            c2358101HCj.LIZJ.add(c2358101HCj2);
        }
    }
}
