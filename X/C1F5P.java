package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F5P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F5P {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C2305271F5e LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1F5P)) {
            return false;
        }
        C1F5P c1f5p = (C1F5P) obj;
        return Intrinsics.areEqual(this.LIZ, c1f5p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1f5p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1f5p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1f5p.LIZLLL) && Intrinsics.areEqual(this.LJ, c1f5p.LJ) && Intrinsics.areEqual(this.LJFF, c1f5p.LJFF) && this.LJI == c1f5p.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C2305271F5e c2305271F5e = this.LJFF;
        return ((iHashCode4 + (c2305271F5e != null ? c2305271F5e.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectInputInfo(raw=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", schemaQuery=");
        sb.append(this.LIZJ);
        sb.append(", urlQuery=");
        sb.append(this.LIZLLL);
        sb.append(", defaultSchema=");
        sb.append(this.LJ);
        sb.append(", reportInfo=");
        sb.append(this.LJFF);
        sb.append(", decodeQueryValue=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1F5P(String raw, String key, String str, String str2, String str3, C2305271F5e c2305271F5e, boolean z) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = raw;
        this.LIZIZ = key;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = c2305271F5e;
        this.LJI = z;
    }
}
