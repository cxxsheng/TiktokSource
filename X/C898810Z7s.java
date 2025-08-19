package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898810Z7s {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898810Z7s)) {
            return false;
        }
        C898810Z7s c898810Z7s = (C898810Z7s) obj;
        return Intrinsics.areEqual(this.LIZ, c898810Z7s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c898810Z7s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c898810Z7s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c898810Z7s.LIZLLL) && Intrinsics.areEqual(this.LJ, c898810Z7s.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPreloadForecastParam(keyword=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", prefetchType=");
        sb.append(this.LIZLLL);
        sb.append(", predictId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C898810Z7s(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
