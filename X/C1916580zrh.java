package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zrh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916580zrh {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C1914680zod LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916580zrh)) {
            return false;
        }
        C1916580zrh c1916580zrh = (C1916580zrh) obj;
        return Intrinsics.areEqual(this.LIZ, c1916580zrh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1916580zrh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1916580zrh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1916580zrh.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoApiBizResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", logId=");
        sb.append(this.LIZJ);
        sb.append(", ditoResponse=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1916580zrh(String str, String str2, String str3, C1914680zod ditoResponse) {
        Intrinsics.checkNotNullParameter(ditoResponse, "ditoResponse");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = ditoResponse;
    }
}
