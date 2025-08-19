package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11iO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19617711iO {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19617711iO)) {
            return false;
        }
        C19617711iO c19617711iO = (C19617711iO) obj;
        return Intrinsics.areEqual(this.LIZ, c19617711iO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19617711iO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19617711iO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19617711iO.LIZLLL) && Intrinsics.areEqual(this.LJ, c19617711iO.LJ) && Intrinsics.areEqual(this.LJFF, c19617711iO.LJFF) && Intrinsics.areEqual(this.LJI, c19617711iO.LJI);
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
        sb.append("VideoAdParams(adLogExtra=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", authorId=");
        sb.append(this.LIZJ);
        sb.append(", anchorId=");
        sb.append(this.LIZLLL);
        sb.append(", anchorType=");
        sb.append(this.LJ);
        sb.append(", value=");
        sb.append(this.LJFF);
        sb.append(", downloadStatus=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19617711iO() {
        this("", "", "", "", "", "", "");
    }

    public C19617711iO(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
