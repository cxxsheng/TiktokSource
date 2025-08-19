package X;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: X.0I6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465460I6z {
    public static Reference LIZ(Field field, Object obj) {
        Type[] actualTypeArguments;
        Type genericType = field.getGenericType();
        if ((genericType instanceof ParameterizedType) && (actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments()) != null && actualTypeArguments.length == 2) {
            Type type = actualTypeArguments[1];
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType instanceof Class) {
                    String name = ((Class) rawType).getName();
                    if (SoftReference.class.getName().equals(name)) {
                        return new SoftReference(obj);
                    }
                    if (WeakReference.class.getName().equals(name)) {
                        return new WeakReference(obj);
                    }
                }
            }
        }
        return new WeakReference(obj);
    }
}
