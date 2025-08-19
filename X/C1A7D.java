package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1A7D, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7D {
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (899 + iHashCode) * 31;
        String str2 = this.LIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" realm=\"");
        sb.append(this.LIZIZ);
        sb.append("\"");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1A7D) {
            C1A7D c1a7d = (C1A7D) obj;
            if (C1292090jcS.LJ(this.LIZ, c1a7d.LIZ) && C1292090jcS.LJ(this.LIZIZ, c1a7d.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1A7D(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
