package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524470pfG {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524470pfG)) {
            return false;
        }
        C1524470pfG c1524470pfG = (C1524470pfG) obj;
        return Intrinsics.areEqual(this.LIZ, c1524470pfG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1524470pfG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1524470pfG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1524470pfG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1524470pfG.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key=");
        sb.append(this.LIZ);
        sb.append(", ver=");
        sb.append(this.LIZIZ);
        sb.append(", exprMd5=");
        sb.append(this.LIZLLL);
        sb.append(", bMd5=");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C1524470pfG(String key, String version, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = key;
        this.LIZIZ = version;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
