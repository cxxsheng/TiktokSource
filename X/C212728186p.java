package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.reflect.Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Map;

/* renamed from: X.186p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212728186p {
    public final C212732186t LIZ;

    public C212728186p() {
        this.LIZ = new C212732186t();
    }

    public C212728186p(C212732186t c212732186t) {
        this.LIZ = c212732186t;
    }

    public final Type[] LIZJ(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            typeArr2[i] = LIZIZ(typeArr[i]);
        }
        return typeArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1873] */
    public final Type LIZIZ(Type type) {
        Type typeLIZIZ;
        Preconditions.checkNotNull(type);
        if (type instanceof TypeVariable) {
            final C212732186t c212732186t = this.LIZ;
            final TypeVariable typeVariable = (TypeVariable) type;
            c212732186t.getClass();
            return c212732186t.LIZ(typeVariable, new C212732186t() { // from class: X.1873
                @Override // X.C212732186t
                public final Type LIZ(TypeVariable typeVariable2, AnonymousClass1873 anonymousClass1873) {
                    if (typeVariable2.getGenericDeclaration().equals(typeVariable.getGenericDeclaration())) {
                        return typeVariable2;
                    }
                    return c212732186t.LIZ(typeVariable2, anonymousClass1873);
                }
            });
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType == null) {
                typeLIZIZ = null;
            } else {
                typeLIZIZ = LIZIZ(ownerType);
            }
            return Types.LJ(typeLIZIZ, (Class) LIZIZ(parameterizedType.getRawType()), LIZJ(parameterizedType.getActualTypeArguments()));
        }
        if (type instanceof GenericArrayType) {
            return Types.LIZJ(LIZIZ(((GenericArrayType) type).getGenericComponentType()));
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            return new Types.WildcardTypeImpl(LIZJ(wildcardType.getLowerBounds()), LIZJ(wildcardType.getUpperBounds()));
        }
        return type;
    }

    public final C212728186p LIZLLL(Map<AnonymousClass1870, ? extends Type> map) {
        boolean zLIZ;
        C212732186t c212732186t = this.LIZ;
        c212732186t.getClass();
        C185F c185fBuilder = ImmutableMap.builder();
        ImmutableMap<AnonymousClass1870, Type> immutableMap = c212732186t.LIZ;
        c185fBuilder.getClass();
        c185fBuilder.LIZJ(immutableMap.entrySet());
        for (Map.Entry<AnonymousClass1870, ? extends Type> entry : map.entrySet()) {
            AnonymousClass1870 key = entry.getKey();
            Type value = entry.getValue();
            key.getClass();
            if (value instanceof TypeVariable) {
                zLIZ = key.LIZ((TypeVariable) value);
            } else {
                zLIZ = false;
            }
            Preconditions.checkArgument(!zLIZ, "Type variable %s bound to itself", key);
            c185fBuilder.LIZIZ(key, value);
        }
        return new C212728186p(new C212732186t(c185fBuilder.LIZ()));
    }

    public static void LIZ(Type type, final Type type2, final Map map) {
        if (type.equals(type2)) {
            return;
        }
        new AbstractC212738186z() { // from class: X.186q
            @Override // X.AbstractC212738186z
            public final void LJ(TypeVariable<?> typeVariable) {
                map.put(new AnonymousClass1870(typeVariable), type2);
            }

            @Override // X.AbstractC212738186z
            public final void LIZIZ(Class<?> cls) {
                if (type2 instanceof WildcardType) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No type mapping from ");
                sb.append(cls);
                sb.append(" to ");
                sb.append(type2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC212738186z
            public final void LIZJ(GenericArrayType genericArrayType) {
                boolean z;
                Type type3 = type2;
                if (type3 instanceof WildcardType) {
                    return;
                }
                Type typeLIZIZ = Types.LIZIZ(type3);
                if (typeLIZIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z, "%s is not an array type.", type2);
                C212728186p.LIZ(genericArrayType.getGenericComponentType(), typeLIZIZ, map);
            }

            @Override // X.AbstractC212738186z
            public final void LIZLLL(ParameterizedType parameterizedType) {
                boolean z;
                Type type3 = type2;
                if (type3 instanceof WildcardType) {
                    return;
                }
                try {
                    ParameterizedType parameterizedType2 = (ParameterizedType) ParameterizedType.class.cast(type3);
                    if (parameterizedType.getOwnerType() != null && parameterizedType2.getOwnerType() != null) {
                        C212728186p.LIZ(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType(), map);
                    }
                    Preconditions.checkArgument(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type2);
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                    if (actualTypeArguments.length == actualTypeArguments2.length) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Preconditions.checkArgument(z, "%s not compatible with %s", parameterizedType, parameterizedType2);
                    for (int i = 0; i < actualTypeArguments.length; i++) {
                        C212728186p.LIZ(actualTypeArguments[i], actualTypeArguments2[i], map);
                    }
                } catch (ClassCastException unused) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(type3);
                    sb.append(" is not a ");
                    sb.append(ParameterizedType.class.getSimpleName());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }

            @Override // X.AbstractC212738186z
            public final void LJFF(WildcardType wildcardType) {
                boolean z;
                Type type3 = type2;
                if (!(type3 instanceof WildcardType)) {
                    return;
                }
                WildcardType wildcardType2 = (WildcardType) type3;
                Type[] upperBounds = wildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType2.getUpperBounds();
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                if (upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z, "Incompatible type: %s vs. %s", wildcardType, type2);
                for (int i = 0; i < upperBounds.length; i++) {
                    C212728186p.LIZ(upperBounds[i], upperBounds2[i], map);
                }
                for (int i2 = 0; i2 < lowerBounds.length; i2++) {
                    C212728186p.LIZ(lowerBounds[i2], lowerBounds2[i2], map);
                }
            }
        }.LIZ(type);
    }
}
