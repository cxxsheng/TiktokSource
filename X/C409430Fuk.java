package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409430Fuk<T> {
    public final Boolean LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409430Fuk)) {
            return false;
        }
        C409430Fuk c409430Fuk = (C409430Fuk) obj;
        return Intrinsics.areEqual(this.LIZ, c409430Fuk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409430Fuk.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        T t2 = this.LIZIZ;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Conditional(condition=");
        sb.append(this.LIZ);
        sb.append(", obj=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T LIZ(T t2) {
        if (Intrinsics.areEqual(this.LIZ, Boolean.TRUE)) {
            return this.LIZIZ;
        }
        return t2;
    }

    public C409430Fuk(Boolean bool, T t2) {
        this.LIZ = bool;
        this.LIZIZ = t2;
    }
}
