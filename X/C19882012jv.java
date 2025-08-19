package X;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* renamed from: X.12jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19882012jv implements ParameterizedType {
    public final Type a;
    public final Type b;
    public final Type[] c;

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.c.clone();
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = Arrays.hashCode(this.c) ^ this.b.hashCode();
        Type type = this.a;
        if (type != null) {
            iHashCode = type.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 ^ iHashCode;
    }

    public final String toString() {
        Type[] typeArr = this.c;
        if (typeArr.length == 0) {
            return C19882112jw.LJIILJJIL(this.b);
        }
        StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
        sb.append(C19882112jw.LJIILJJIL(this.b));
        sb.append("<");
        sb.append(C19882112jw.LJIILJJIL(this.c[0]));
        for (int i = 1; i < this.c.length; i++) {
            sb.append(", ");
            sb.append(C19882112jw.LJIILJJIL(this.c[i]));
        }
        sb.append(">");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ParameterizedType) && C19882112jw.LIZJ(this, (Type) obj)) {
            return true;
        }
        return false;
    }

    public C19882012jv(Type type, Type type2, Type... typeArr) {
        boolean z;
        if (type2 instanceof Class) {
            if (type == null) {
                z = true;
            } else {
                z = false;
            }
            if (z != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            C19882112jw.LIZ(type3, "typeArgument == null");
            C19882112jw.LIZIZ(type3);
        }
        this.a = type;
        this.b = type2;
        this.c = (Type[]) typeArr.clone();
    }
}
