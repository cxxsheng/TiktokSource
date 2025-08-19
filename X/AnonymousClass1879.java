package X;

import java.lang.reflect.Constructor;
import java.lang.reflect.TypeVariable;

/* renamed from: X.1879, reason: invalid class name */
/* loaded from: classes39.dex */
public class AnonymousClass1879<T> extends C187A<T, T> {
    public final Constructor<?> c;

    @Override // java.lang.reflect.GenericDeclaration
    public final TypeVariable<?>[] getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = getDeclaringClass().getTypeParameters();
        TypeVariable<Constructor<?>>[] typeParameters2 = this.c.getTypeParameters();
        TypeVariable<?>[] typeVariableArr = new TypeVariable[typeParameters.length + typeParameters2.length];
        System.arraycopy(typeParameters, 0, typeVariableArr, 0, typeParameters.length);
        System.arraycopy(typeParameters2, 0, typeVariableArr, typeParameters.length, typeParameters2.length);
        return typeVariableArr;
    }

    public AnonymousClass1879(Constructor<?> constructor) {
        super(constructor);
        this.c = constructor;
    }
}
