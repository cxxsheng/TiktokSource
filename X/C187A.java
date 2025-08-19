package X;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;

/* renamed from: X.187A, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C187A<T, R> extends C187B implements GenericDeclaration {
    @Override // X.C187B, java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) super.getDeclaringClass();
    }

    public <M extends AccessibleObject & Member> C187A(M m2) {
        super(m2);
    }
}
