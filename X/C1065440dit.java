package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065440dit {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1065440dit)) {
            return false;
        }
        C1065440dit c1065440dit = (C1065440dit) obj;
        return this.LIZ == c1065440dit.LIZ && Intrinsics.areEqual(this.LIZIZ, c1065440dit.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1065440dit.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1065440dit.LIZLLL) && Intrinsics.areEqual(this.LJ, c1065440dit.LJ) && this.LJFF == c1065440dit.LJFF && this.LJI == c1065440dit.LJI && Intrinsics.areEqual(this.LJII, c1065440dit.LJII);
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

    public C1065440dit() {
        this("", "", "", "", 0, "", 0, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1065440dit(int i, String str, String str2, String str3, String enterType) {
        this(str, str2, str3, "", 0, enterType, i, false);
        Intrinsics.checkNotNullParameter(enterType, "enterType");
    }

    public C1065440dit(String str, String str2, String str3, String str4, int i, String enterType, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = i2;
        this.LJII = enterType;
    }
}
