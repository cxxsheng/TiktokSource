package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0djA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065610djA {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final String LJII;

    public C1065610djA() {
        this(null, null, null, null, 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1065610djA)) {
            return false;
        }
        C1065610djA c1065610djA = (C1065610djA) obj;
        return this.LIZ == c1065610djA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1065610djA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1065610djA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1065610djA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1065610djA.LJ) && this.LJFF == c1065610djA.LJFF && this.LJI == c1065610djA.LJI && Intrinsics.areEqual(this.LJII, c1065610djA.LJII);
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
        return ((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + this.LJII.hashCode();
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
        sb.append(", enterType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1065610djA(String str, String str2, String str3, String str4, int i, int i2) {
        str = (i2 & 2) != 0 ? "" : str;
        str2 = (i2 & 4) != 0 ? "" : str2;
        str3 = (i2 & 8) != 0 ? "" : str3;
        str4 = (i2 & 16) != 0 ? "" : str4;
        i = (i2 & 64) != 0 ? 0 : i;
        String enterType = (i2 & 128) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        this.LIZ = 0;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = false;
        this.LJI = i;
        this.LJII = enterType;
    }
}
