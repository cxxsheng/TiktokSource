package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KN1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KN1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public C0KN1() {
        this(null, null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KN1)) {
            return false;
        }
        C0KN1 c0kn1 = (C0KN1) obj;
        return Intrinsics.areEqual(this.LIZ, c0kn1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kn1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kn1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kn1.LIZLLL) && Intrinsics.areEqual(this.LJ, c0kn1.LJ) && Intrinsics.areEqual(this.LJFF, c0kn1.LJFF) && Intrinsics.areEqual(this.LJI, c0kn1.LJI);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageMonitorModel(id=");
        sb.append(this.LIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZIZ);
        sb.append(", uri=");
        sb.append(this.LIZJ);
        sb.append(", vid=");
        sb.append(this.LIZLLL);
        sb.append(", path=");
        sb.append(this.LJ);
        sb.append(", contentSource=");
        sb.append(this.LJFF);
        sb.append(", url=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KN1(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        str5 = (i & 16) != 0 ? null : str5;
        str6 = (i & 32) != 0 ? null : str6;
        str7 = (i & 64) != 0 ? null : str7;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
