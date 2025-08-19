package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192600h1z implements ParameterizedType {
    public final Type a;
    public final Type[] b;

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return null;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.a;
    }

    public static void LIZIZ(Type type) {
        Class cls;
        if ((type instanceof Class) && (cls = (Class) type) != null && cls.isPrimitive()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParameterizedType doesn't support primitive Type: ");
            sb.append(type);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public C1192600h1z(Type rawType, Type[] actualTypes) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(actualTypes, "actualTypes");
        this.a = rawType;
        this.b = actualTypes;
        LIZIZ(rawType);
        for (Type type : actualTypes) {
            LIZIZ(type);
        }
    }
}
