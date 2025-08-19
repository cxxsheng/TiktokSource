package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F5J, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F5J {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1F5J)) {
            return false;
        }
        C1F5J c1f5j = (C1F5J) obj;
        return Intrinsics.areEqual(this.LIZ, c1f5j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1f5j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1f5j.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1f5j.LIZLLL) && Intrinsics.areEqual(this.LJ, c1f5j.LJ);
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
        sb.append("WebcastRedirectInfo(raw=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", schemaQuery=");
        sb.append(this.LIZJ);
        sb.append(", urlQuery=");
        sb.append(this.LIZLLL);
        sb.append(", defaultSchema=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1F5J(String raw, String key, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = raw;
        this.LIZIZ = key;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
