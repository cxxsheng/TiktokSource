package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484990oda {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484990oda)) {
            return false;
        }
        C1484990oda c1484990oda = (C1484990oda) obj;
        return Intrinsics.areEqual(this.LIZ, c1484990oda.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1484990oda.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogInfo(title=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1484990oda(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
