package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.186z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212738186z {
    public final Set<Type> LIZ = new HashSet();

    public void LIZIZ(Class<?> cls) {
    }

    public void LIZJ(GenericArrayType genericArrayType) {
    }

    public void LIZLLL(ParameterizedType parameterizedType) {
    }

    public abstract void LJ(TypeVariable<?> typeVariable);

    public abstract void LJFF(WildcardType wildcardType);

    public final void LIZ(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && ((HashSet) this.LIZ).add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        LJ((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        LJFF((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        LIZLLL((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        LIZIZ((Class) type);
                    } else if (type instanceof GenericArrayType) {
                        LIZJ((GenericArrayType) type);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown type: ");
                        sb.append(type);
                        throw new AssertionError(StringBuilderCache.release(sb));
                    }
                } catch (Throwable th) {
                    ((HashSet) this.LIZ).remove(type);
                    throw th;
                }
            }
        }
    }
}
