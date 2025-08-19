package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.0HGE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGE {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZLLL);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PackageVerifyInfo{mType=");
        if (this.LIZJ != 1) {
            str = "Unknown";
        } else {
            str = "Md5";
        }
        sb.append(str);
        sb.append(", mSize=");
        sb.append(this.LIZ);
        sb.append(", mFileSize=");
        sb.append(this.LIZIZ);
        sb.append(", mValue='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0HGE.class != obj.getClass()) {
            return false;
        }
        C0HGE c0hge = (C0HGE) obj;
        if (this.LIZJ == c0hge.LIZJ && this.LIZ == c0hge.LIZ && this.LIZIZ == c0hge.LIZIZ && Objects.equals(this.LIZLLL, c0hge.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C0HGE(int i, int i2, long j, String str) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = str;
    }
}
