package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Gvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435570Gvo {
    public final Class<?> LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        int iHashCode;
        Class<?> cls = this.LIZ;
        int iHashCode2 = 0;
        if (cls == null) {
            iHashCode = 0;
        } else {
            iHashCode = cls.hashCode();
        }
        int i = (iHashCode + 31) * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return i + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageType [paramClass=");
        sb.append(this.LIZ.getName());
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C435570Gvo.class != obj.getClass()) {
            return false;
        }
        C435570Gvo c435570Gvo = (C435570Gvo) obj;
        Class<?> cls = this.LIZ;
        if (cls == null) {
            if (c435570Gvo.LIZ != null) {
                return false;
            }
        } else if (!cls.equals(c435570Gvo.LIZ)) {
            return false;
        }
        String str = this.LIZIZ;
        if (str == null) {
            if (c435570Gvo.LIZIZ != null) {
                return false;
            }
        } else if (!str.equals(c435570Gvo.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C435570Gvo(Class<?> cls, String str) {
        this.LIZIZ = "default_tag";
        this.LIZ = cls;
        this.LIZIZ = str;
    }
}
