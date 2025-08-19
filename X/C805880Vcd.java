package X;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: X.0Vcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805880Vcd implements ParameterizedType {
    public final Type a;
    public final Type b;
    public final Type[] c;

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.a;
    }

    public C805880Vcd(Type type, Type type2, Type[] typeArr) {
        this.a = type;
        this.b = type2;
        this.c = typeArr;
    }
}
