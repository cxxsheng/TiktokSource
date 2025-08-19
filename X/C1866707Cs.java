package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1866707Cs {

    @SerializedName("has_life_permission")
    public final boolean LIZ;

    @SerializedName("life_card_link_v2")
    public final String LIZIZ;

    @SerializedName("life_no_card_link_v2")
    public final String LIZJ;

    @SerializedName("business_config")
    public final C1866607Cr LIZLLL;

    @SerializedName("user_config")
    public final C1866607Cr LJ;

    @SerializedName("pop_title")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1866707Cs)) {
            return false;
        }
        C1866707Cs c1866707Cs = (C1866707Cs) obj;
        return this.LIZ == c1866707Cs.LIZ && Intrinsics.areEqual(this.LIZIZ, c1866707Cs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1866707Cs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1866707Cs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1866707Cs.LJ) && Intrinsics.areEqual(this.LJFF, c1866707Cs.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1866607Cr c1866607Cr = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1866607Cr == null ? 0 : c1866607Cr.hashCode())) * 31;
        C1866607Cr c1866607Cr2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1866607Cr2 == null ? 0 : c1866607Cr2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponEntry(hasLifePermission=");
        sb.append(this.LIZ);
        sb.append(", lifeCardLink=");
        sb.append(this.LIZIZ);
        sb.append(", lifeNoCardLink=");
        sb.append(this.LIZJ);
        sb.append(", businessConfig=");
        sb.append(this.LIZLLL);
        sb.append(", userConfig=");
        sb.append(this.LJ);
        sb.append(", popTitle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1866607Cr LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final C1866607Cr LJFF() {
        return this.LJ;
    }

    public C1866707Cs() {
        this(false, null, null, null, null, null);
    }

    public C1866707Cs(boolean z, String str, String str2, C1866607Cr c1866607Cr, C1866607Cr c1866607Cr2, String str3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c1866607Cr;
        this.LJ = c1866607Cr2;
        this.LJFF = str3;
    }
}
