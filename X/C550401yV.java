package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;

/* renamed from: X.01yV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C550401yV {
    public final Type LIZ;
    public final String LIZIZ;
    public int LIZJ = Integer.MIN_VALUE;

    public final int hashCode() {
        int iHashCode;
        if (this.LIZJ == Integer.MIN_VALUE) {
            int iHashCode2 = this.LIZ.hashCode();
            String str = this.LIZIZ;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            this.LIZJ = iHashCode2 ^ iHashCode;
        }
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceKey{");
        sb.append(String.valueOf(this.LIZ));
        sb.append(" ");
        sb.append(this.LIZIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C550401yV)) {
            return false;
        }
        C550401yV c550401yV = (C550401yV) obj;
        Type type = c550401yV.LIZ;
        Type type2 = this.LIZ;
        if (type != type2 && (type == null || !type.equals(type2))) {
            return false;
        }
        String str = c550401yV.LIZIZ;
        String str2 = this.LIZIZ;
        if (str != str2 && (str == null || !str.equals(str2))) {
            return false;
        }
        return true;
    }

    public C550401yV(String str, Type type) {
        this.LIZ = type;
        this.LIZIZ = str;
    }
}
