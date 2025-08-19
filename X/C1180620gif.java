package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180620gif {

    @SerializedName("show_days")
    public int LIZ;

    @SerializedName("no_click_show_days")
    public int LIZIZ;

    @SerializedName("last_show_day")
    public String LIZJ;

    @SerializedName("last_click_day")
    public String LIZLLL;

    @SerializedName("total_show_days")
    public int LJ;

    @SerializedName("no_click_total_show_days")
    public int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1180620gif)) {
            return false;
        }
        C1180620gif c1180620gif = (C1180620gif) obj;
        return this.LIZ == c1180620gif.LIZ && this.LIZIZ == c1180620gif.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1180620gif.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1180620gif.LIZLLL) && this.LJ == c1180620gif.LJ && this.LJFF == c1180620gif.LJFF;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabImageInfoForKeva(showDays=");
        sb.append(this.LIZ);
        sb.append(", noClickShowDays=");
        sb.append(this.LIZIZ);
        sb.append(", lastShowDay=");
        sb.append(this.LIZJ);
        sb.append(", lastClickDay=");
        sb.append(this.LIZLLL);
        sb.append(", totalShowDays=");
        sb.append(this.LJ);
        sb.append(", noClickTotalShowDays=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C1180620gif() {
        this(0, 0, null, null, 0, 0);
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(int i) {
        this.LIZIZ = i;
    }

    public final void LJII(int i) {
        this.LJFF = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZ = i;
    }

    public final void LJIIIZ(int i) {
        this.LJ = i;
    }

    public C1180620gif(int i, int i2, String str, String str2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
