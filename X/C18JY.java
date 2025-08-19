package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18JY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18JY {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final int LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C18JY() {
        String str = null;
        this(str, str, str, 0L, 0, str, str, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18JY)) {
            return false;
        }
        C18JY c18jy = (C18JY) obj;
        return this.LIZ == c18jy.LIZ && Intrinsics.areEqual(this.LIZIZ, c18jy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18jy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18jy.LIZLLL) && Intrinsics.areEqual(this.LJ, c18jy.LJ) && this.LJFF == c18jy.LJFF && Intrinsics.areEqual(this.LJI, c18jy.LJI) && this.LJII == c18jy.LJII;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF) * 31;
        String str5 = this.LJI;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CalendarModel(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", displayName=");
        sb.append(this.LIZJ);
        sb.append(", accountType=");
        sb.append(this.LIZLLL);
        sb.append(", accountName=");
        sb.append(this.LJ);
        sb.append(", visible=");
        sb.append(this.LJFF);
        sb.append(", ownerAccount=");
        sb.append(this.LJI);
        sb.append(", accessLevel=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18JY(String str, long j, String str2, String str3, int i, int i2, String str4, String str5) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i;
        this.LJI = str5;
        this.LJII = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C18JY(String str, String str2, String str3, long j, int i, String str4, String str5, int i2) {
        int i3;
        int i4 = i;
        String str6 = str3;
        String str7 = str4;
        String str8 = str2;
        String str9 = str;
        long j2 = (i2 & 1) != 0 ? 0L : j;
        str9 = (i2 & 2) != 0 ? null : str9;
        str8 = (i2 & 4) != 0 ? null : str8;
        str6 = (i2 & 8) != 0 ? null : str6;
        str7 = (i2 & 16) != 0 ? null : str7;
        i4 = (i2 & 32) != 0 ? 0 : i4;
        String str10 = (i2 & 64) == 0 ? str5 : null;
        if ((i2 & 128) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        this(str9, j2, str8, str6, i4, i3, str7, str10);
    }
}
