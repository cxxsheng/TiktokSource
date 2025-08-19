package X;

import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0X0O, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X0O {
    public static final <T> T LIZIZ(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) C0X0N.LIZIZ(JvmClassMappingKt.getJavaObjectType(kClass));
    }

    public static final <T> T LIZJ(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        T t2 = (T) C0X0N.LIZIZ(cls);
        Intrinsics.checkNotNull(t2);
        return t2;
    }

    public static final <T> T LIZLLL(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        T t2 = (T) C0X0N.LIZIZ(JvmClassMappingKt.getJavaObjectType(kClass));
        Intrinsics.checkNotNull(t2);
        return t2;
    }

    public static final <T> void LIZ(KClass<T> kClass, T instance) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(instance, "instance");
        C0X0N.LIZJ(kClass, instance);
    }
}
