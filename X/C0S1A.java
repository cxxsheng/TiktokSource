package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1A, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S1A {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S1A)) {
            return false;
        }
        C0S1A c0s1a = (C0S1A) obj;
        return Intrinsics.areEqual(this.LIZ, c0s1a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0s1a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0s1a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0s1a.LIZLLL) && Intrinsics.areEqual(this.LJ, c0s1a.LJ) && Intrinsics.areEqual(this.LJFF, c0s1a.LJFF) && this.LJI == c0s1a.LJI && this.LJII == c0s1a.LJII;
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
        return ((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.LJI) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LyricInfo(stickerId=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", fontPath=");
        sb.append(this.LIZLLL);
        sb.append(", fontId=");
        sb.append(this.LJ);
        sb.append(", lyrics=");
        sb.append(this.LJFF);
        sb.append(", audioStartTime=");
        sb.append(this.LJI);
        sb.append(", lyricColor=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0S1A(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = i;
        this.LJII = i2;
    }
}
