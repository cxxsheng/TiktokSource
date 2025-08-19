package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0VVH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VVH {
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        String str = this.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(": ");
        String str3 = this.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0VVH.class != obj.getClass()) {
            return false;
        }
        C0VVH c0vvh = (C0VVH) obj;
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c0vvh.LIZ)) {
                return false;
            }
        } else if (c0vvh.LIZ != null) {
            return false;
        }
        String str2 = this.LIZIZ;
        String str3 = c0vvh.LIZIZ;
        if (str2 != null) {
            if (!str2.equals(str3)) {
                return false;
            }
        } else if (str3 != null) {
            return false;
        }
        return true;
    }

    public C0VVH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
