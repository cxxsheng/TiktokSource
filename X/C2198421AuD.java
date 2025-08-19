package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198421AuD {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2198421AuD)) {
            return false;
        }
        C2198421AuD c2198421AuD = (C2198421AuD) obj;
        return Intrinsics.areEqual(this.LIZ, c2198421AuD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2198421AuD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2198421AuD.LIZJ) && this.LIZLLL == c2198421AuD.LIZLLL && this.LJ == c2198421AuD.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubtitleIconConfig(id=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", clickCount=");
        sb.append(this.LIZLLL);
        sb.append(", showCount=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2198421AuD(String str, String str2, String str3, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
