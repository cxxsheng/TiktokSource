package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.reflect.Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.186u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212733186u {
    public final AtomicInteger LIZ;

    public C212733186u() {
        this(new AtomicInteger());
    }

    public C212733186u(AtomicInteger atomicInteger) {
        this.LIZ = atomicInteger;
    }

    public TypeVariable<?> LIZIZ(Type[] typeArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("capture#");
        sb.append(this.LIZ.incrementAndGet());
        sb.append("-of ? extends ");
        sb.append(Joiner.on('&').join(typeArr));
        return Types.LIZLLL(C212733186u.class, StringBuilderCache.release(sb), typeArr);
    }

    public final Type LIZ(Type type) {
        Type typeLIZ;
        Preconditions.checkNotNull(type);
        if ((type instanceof Class) || (type instanceof TypeVariable)) {
            return type;
        }
        if (type instanceof GenericArrayType) {
            return Types.LIZJ(new C212733186u(this.LIZ).LIZ(((GenericArrayType) type).getGenericComponentType()));
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i = 0; i < actualTypeArguments.length; i++) {
                final TypeVariable typeVariable = typeParameters[i];
                final AtomicInteger atomicInteger = this.LIZ;
                actualTypeArguments[i] = new C212733186u(atomicInteger) { // from class: X.186y
                    @Override // X.C212733186u
                    public final TypeVariable<?> LIZIZ(Type[] typeArr) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                        linkedHashSet.addAll(Arrays.asList(typeVariable.getBounds()));
                        if (linkedHashSet.size() > 1) {
                            linkedHashSet.remove(Object.class);
                        }
                        return super.LIZIZ((Type[]) linkedHashSet.toArray(new Type[0]));
                    }
                }.LIZ(actualTypeArguments[i]);
            }
            C212733186u c212733186u = new C212733186u(this.LIZ);
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType == null) {
                typeLIZ = null;
            } else {
                typeLIZ = c212733186u.LIZ(ownerType);
            }
            return Types.LJ(typeLIZ, cls, actualTypeArguments);
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length == 0) {
                return LIZIZ(wildcardType.getUpperBounds());
            }
            return type;
        }
        throw new AssertionError("must have been one of the known types");
    }
}
