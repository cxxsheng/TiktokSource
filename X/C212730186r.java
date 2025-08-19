package X;

import com.google.common.base.Preconditions;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.186r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212730186r extends AbstractC212738186z {
    public static final C212733186u LIZJ = new C212733186u();
    public final Map<AnonymousClass1870, Type> LIZIZ = new HashMap();

    @Override // X.AbstractC212738186z
    public final void LJ(TypeVariable<?> typeVariable) {
        LIZ(typeVariable.getBounds());
    }

    @Override // X.AbstractC212738186z
    public final void LJFF(WildcardType wildcardType) {
        LIZ(wildcardType.getUpperBounds());
    }

    @Override // X.AbstractC212738186z
    public final void LIZIZ(Class<?> cls) {
        LIZ(cls.getGenericSuperclass());
        LIZ(cls.getGenericInterfaces());
    }

    @Override // X.AbstractC212738186z
    public final void LIZLLL(ParameterizedType parameterizedType) {
        boolean z;
        boolean zLIZ;
        AnonymousClass1870 anonymousClass1870;
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (typeParameters.length == actualTypeArguments.length) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        for (int i = 0; i < typeParameters.length; i++) {
            AnonymousClass1870 anonymousClass18702 = new AnonymousClass1870(typeParameters[i]);
            Type type = actualTypeArguments[i];
            if (!((HashMap) this.LIZIZ).containsKey(anonymousClass18702)) {
                Type type2 = type;
                while (true) {
                    if (type2 != null) {
                        boolean z2 = type2 instanceof TypeVariable;
                        if (z2) {
                            zLIZ = anonymousClass18702.LIZ((TypeVariable) type2);
                        } else {
                            zLIZ = false;
                        }
                        AnonymousClass1870 anonymousClass18703 = null;
                        if (!zLIZ) {
                            Map<AnonymousClass1870, Type> map = this.LIZIZ;
                            if (z2) {
                                anonymousClass18703 = new AnonymousClass1870((TypeVariable) type2);
                            }
                            type2 = (Type) ((HashMap) map).get(anonymousClass18703);
                        } else {
                            while (type != null) {
                                Map<AnonymousClass1870, Type> map2 = this.LIZIZ;
                                if (type instanceof TypeVariable) {
                                    anonymousClass1870 = new AnonymousClass1870((TypeVariable) type);
                                } else {
                                    anonymousClass1870 = null;
                                }
                                type = (Type) ((HashMap) map2).remove(anonymousClass1870);
                            }
                        }
                    } else {
                        ((HashMap) this.LIZIZ).put(anonymousClass18702, type);
                        break;
                    }
                }
            }
        }
        LIZ(cls);
        LIZ(parameterizedType.getOwnerType());
    }
}
