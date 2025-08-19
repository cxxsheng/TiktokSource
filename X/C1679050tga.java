package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679050tga {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1679050tga)) {
            return false;
        }
        C1679050tga c1679050tga = (C1679050tga) obj;
        return Intrinsics.areEqual(this.LIZ, c1679050tga.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1679050tga.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1679050tga.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1679050tga.LIZLLL) && Intrinsics.areEqual(this.LJ, c1679050tga.LJ) && Intrinsics.areEqual(this.LJFF, c1679050tga.LJFF) && Intrinsics.areEqual(this.LJI, c1679050tga.LJI) && Intrinsics.areEqual(this.LJII, c1679050tga.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1679050tga.LJIIIIZZ);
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
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaySettingsUi(keepBgPlayLeftText=");
        sb.append(this.LIZ);
        sb.append(", keepBgPlayDesc=");
        sb.append(this.LIZIZ);
        sb.append(", feedPipLeftText=");
        sb.append(this.LIZJ);
        sb.append(", feedPipDesc=");
        sb.append(this.LIZLLL);
        sb.append(", feedSharePipLeftText=");
        sb.append(this.LJ);
        sb.append(", feedSharePipDesc=");
        sb.append(this.LJFF);
        sb.append(", muteLeftText=");
        sb.append(this.LJI);
        sb.append(", padPipLeftText=");
        sb.append(this.LJII);
        sb.append(", padPipDesc=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1679050tga(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
    }
}
