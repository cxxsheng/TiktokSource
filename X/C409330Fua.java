package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409330Fua<T> {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409330Fua)) {
            return false;
        }
        C409330Fua c409330Fua = (C409330Fua) obj;
        return Intrinsics.areEqual(this.LIZ, c409330Fua.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409330Fua.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchRequestData(key=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409330Fua(String key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = t2;
    }
}
