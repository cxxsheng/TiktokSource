package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763460TqP {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763460TqP)) {
            return false;
        }
        C763460TqP c763460TqP = (C763460TqP) obj;
        return this.LIZ == c763460TqP.LIZ && Intrinsics.areEqual(this.LIZIZ, c763460TqP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c763460TqP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c763460TqP.LIZLLL) && Intrinsics.areEqual(this.LJ, c763460TqP.LJ) && this.LJFF == c763460TqP.LJFF && this.LJI == c763460TqP.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionEditTextParam(type=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", secUid=");
        sb.append(this.LIZLLL);
        sb.append(", atUserType=");
        sb.append(this.LJ);
        sb.append(", isStarAtlas=");
        sb.append(this.LJFF);
        sb.append(", followStatus=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C763460TqP() {
        this(0, "", "", 0, false, "", "");
    }

    public C763460TqP(int i, String str, String str2, String str3, int i2) {
        this(i, str, str2, i2, false, str3, "");
    }

    public C763460TqP(int i, String str, String str2, int i2, boolean z, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = i2;
    }
}
