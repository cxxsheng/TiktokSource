package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XX {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C01XX() {
        String str = null;
        this(0, str, str, str, str, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XX)) {
            return false;
        }
        C01XX c01xx = (C01XX) obj;
        return this.LIZ == c01xx.LIZ && Intrinsics.areEqual(this.LIZIZ, c01xx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01xx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01xx.LIZLLL) && Intrinsics.areEqual(this.LJ, c01xx.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkVideoIntroduceVo(type=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", des=");
        sb.append(this.LIZJ);
        sb.append(", pic1Url=");
        sb.append(this.LIZLLL);
        sb.append(", pic2Url=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01XX(int i, String str, String str2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }

    public /* synthetic */ C01XX(int i, String str, String str2, String str3, String str4, int i2) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) == 0 ? str4 : null);
    }
}
