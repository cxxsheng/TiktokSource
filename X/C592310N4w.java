package X;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: X.0N4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592310N4w implements ParameterizedType {
    public final /* synthetic */ Class<?> a;
    public final /* synthetic */ Type[] b;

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

    public C592310N4w(Class<?> cls, Type[] typeArr) {
        this.a = cls;
        this.b = typeArr;
    }
}
