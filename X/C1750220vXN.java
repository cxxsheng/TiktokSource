package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750220vXN {

    @SerializedName("bar_type")
    public final int LIZ;

    @SerializedName("bar_icon_dark")
    public final String LIZIZ;

    @SerializedName("bar_icon_light")
    public final String LIZJ;

    @SerializedName("bar_text")
    public final C20955082s LIZLLL;

    @SerializedName("bar_button")
    public final C1750230vXO LJ;

    @SerializedName("can_close")
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750220vXN)) {
            return false;
        }
        C1750220vXN c1750220vXN = (C1750220vXN) obj;
        return this.LIZ == c1750220vXN.LIZ && Intrinsics.areEqual(this.LIZIZ, c1750220vXN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1750220vXN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1750220vXN.LIZLLL) && Intrinsics.areEqual(this.LJ, c1750220vXN.LJ) && this.LJFF == c1750220vXN.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C20955082s c20955082s = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c20955082s == null ? 0 : c20955082s.hashCode())) * 31;
        C1750230vXO c1750230vXO = this.LJ;
        return ((iHashCode3 + (c1750230vXO != null ? c1750230vXO.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralFloatingBar(barType=");
        sb.append(this.LIZ);
        sb.append(", barIconDark=");
        sb.append(this.LIZIZ);
        sb.append(", barIconLight=");
        sb.append(this.LIZJ);
        sb.append(", barText=");
        sb.append(this.LIZLLL);
        sb.append(", barButton=");
        sb.append(this.LJ);
        sb.append(", canClose=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1750230vXO LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final C20955082s LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public C1750220vXN() {
        this(0, null, null, null, null, true);
    }

    public C1750220vXN(int i, String str, String str2, C20955082s c20955082s, C1750230vXO c1750230vXO, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c20955082s;
        this.LJ = c1750230vXO;
        this.LJFF = z;
    }
}
