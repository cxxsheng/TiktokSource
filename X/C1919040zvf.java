package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919040zvf {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919040zvf)) {
            return false;
        }
        C1919040zvf c1919040zvf = (C1919040zvf) obj;
        return Intrinsics.areEqual(this.LIZ, c1919040zvf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919040zvf.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EliteCenterEntrance(title=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1919040zvf() {
        this(null, null);
    }

    public C1919040zvf(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
