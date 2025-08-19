package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024430cek {

    @SerializedName("index")
    public int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("subtitle")
    public final String LIZJ;

    @SerializedName("empty_msg")
    public final String LIZLLL;

    @SerializedName("empty_button_msg")
    public final String LJ;

    @SerializedName("bottom_msg")
    public final String LJFF;

    @SerializedName("view_type")
    public final int LJI;

    @SerializedName("interactive_button")
    public final C021L LJII;

    @SerializedName("toast_type")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1024430cek)) {
            return false;
        }
        C1024430cek c1024430cek = (C1024430cek) obj;
        return this.LIZ == c1024430cek.LIZ && Intrinsics.areEqual(this.LIZIZ, c1024430cek.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1024430cek.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1024430cek.LIZLLL) && Intrinsics.areEqual(this.LJ, c1024430cek.LJ) && Intrinsics.areEqual(this.LJFF, c1024430cek.LJFF) && this.LJI == c1024430cek.LJI && Intrinsics.areEqual(this.LJII, c1024430cek.LJII) && this.LJIIIIZZ == c1024430cek.LJIIIIZZ;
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
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJI) * 31;
        C021L c021l = this.LJII;
        return ((iHashCode5 + (c021l != null ? c021l.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastViewData(index=");
        sb.append(this.LIZ);
        sb.append(", lastViewHint=");
        sb.append(this.LIZIZ);
        sb.append(", lastViewSubHint=");
        sb.append(this.LIZJ);
        sb.append(", reinforceHintMsg=");
        sb.append(this.LIZLLL);
        sb.append(", reinforceHintButtonMsg=");
        sb.append(this.LJ);
        sb.append(", bottomMsg=");
        sb.append(this.LJFF);
        sb.append(", viewType=");
        sb.append(this.LJI);
        sb.append(", interactiveButton=");
        sb.append(this.LJII);
        sb.append(", toastType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final C021L LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public C1024430cek() {
        this(-1, "", "", "", "", "", 0, null, 0);
    }

    public final void LJII(int i) {
        this.LIZ = i;
    }

    public C1024430cek(int i, String str, String str2, String str3, String str4, String str5, int i2, C021L c021l, int i3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = i2;
        this.LJII = c021l;
        this.LJIIIIZZ = i3;
    }
}
