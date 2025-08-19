package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859100yMz {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1859100yMz)) {
            return false;
        }
        C1859100yMz c1859100yMz = (C1859100yMz) obj;
        return Intrinsics.areEqual(this.LIZ, c1859100yMz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1859100yMz.LIZIZ) && this.LIZJ == c1859100yMz.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionUpdateEvent(sessionId=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", updateType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1859100yMz(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
