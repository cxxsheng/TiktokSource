package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.0Tgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757540Tgr {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;

    public C757540Tgr() {
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ});
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(");
        sb.append(this.LIZJ);
        sb.append(": ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C757540Tgr.class != obj.getClass()) {
            return false;
        }
        C757540Tgr c757540Tgr = (C757540Tgr) obj;
        if (this.LIZ == c757540Tgr.LIZ && this.LIZIZ == c757540Tgr.LIZIZ) {
            String str = this.LIZJ;
            String str2 = c757540Tgr.LIZJ;
            if (str == str2 || (str != null && str.equals(str2))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C757540Tgr(String str, int i, int i2) {
        this.LIZJ = str;
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
