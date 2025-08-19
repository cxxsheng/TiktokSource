package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849850XFk {

    @SerializedName("module_type")
    public final String LIZ;

    @SerializedName("module_title")
    public final String LIZIZ;

    @SerializedName("module_support_tabs")
    public final List<String> LIZJ;

    @SerializedName("items")
    public final List<C0XHP> LIZLLL;

    @SerializedName("module_show_close_button")
    public final boolean LJ;

    @SerializedName("module_show_threshold")
    public final int LJFF;

    @SerializedName("module_id")
    public final String LJI;

    @SerializedName("module_pos")
    public final String LJII;

    @SerializedName("bottom_button_style")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C849850XFk)) {
            return false;
        }
        C849850XFk c849850XFk = (C849850XFk) obj;
        return Intrinsics.areEqual(this.LIZ, c849850XFk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c849850XFk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c849850XFk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c849850XFk.LIZLLL) && this.LJ == c849850XFk.LJ && this.LJFF == c849850XFk.LJFF && Intrinsics.areEqual(this.LJI, c849850XFk.LJI) && Intrinsics.areEqual(this.LJII, c849850XFk.LJII) && this.LJIIIIZZ == c849850XFk.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<C0XHP> list2 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        String str3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModuleBean(moduleType=");
        sb.append(this.LIZ);
        sb.append(", moduleTitle=");
        sb.append(this.LIZIZ);
        sb.append(", moduleSupportTabs=");
        sb.append(this.LIZJ);
        sb.append(", items=");
        sb.append(this.LIZLLL);
        sb.append(", moduleShowCloseButton=");
        sb.append(this.LJ);
        sb.append(", moduleShowThreshold=");
        sb.append(this.LJFF);
        sb.append(", moduleId=");
        sb.append(this.LJI);
        sb.append(", modulePos=");
        sb.append(this.LJII);
        sb.append(", bottomButtonStyle=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final List<C0XHP> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final List<String> LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public C849850XFk() {
        this("", "", null, null, false, 0, "", "", 0);
    }

    public static C849850XFk LIZ(C849850XFk c849850XFk, List list) {
        return new C849850XFk(c849850XFk.LIZ, c849850XFk.LIZIZ, c849850XFk.LIZJ, list, c849850XFk.LJ, c849850XFk.LJFF, c849850XFk.LJI, c849850XFk.LJII, c849850XFk.LJIIIIZZ);
    }

    public C849850XFk(String str, String str2, List<String> list, List<C0XHP> list2, boolean z, int i, String str3, String str4, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = z;
        this.LJFF = i;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = i2;
    }
}
