package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZI, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZI {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TZI)) {
            return false;
        }
        C0TZI c0tzi = (C0TZI) obj;
        return this.LIZ == c0tzi.LIZ && this.LIZIZ == c0tzi.LIZIZ && this.LIZJ == c0tzi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0tzi.LIZLLL) && Intrinsics.areEqual(this.LJ, c0tzi.LJ);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageMetaInfo(with=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", rotation=");
        sb.append(this.LIZJ);
        sb.append(", mimeType=");
        sb.append(this.LIZLLL);
        sb.append(", colorSpace=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TZI() {
        this(0, 0, -1, null, null);
    }

    public C0TZI(int i, int i2, int i3, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
