package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XFY {

    @SerializedName("sub_title")
    public final String LIZ;

    @SerializedName("first_page_module")
    public final C849850XFk LIZIZ;

    @SerializedName("first_page_modules")
    public final List<C849850XFk> LIZJ;

    @SerializedName("sidebar")
    public final C0XPC LIZLLL;

    @SerializedName("ui_config")
    public final C829490WZc LJ;

    @SerializedName("diff_component")
    public final Boolean LJFF;

    @SerializedName("setting_page_item")
    public final C0XHP LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XFY)) {
            return false;
        }
        C0XFY c0xfy = (C0XFY) obj;
        return Intrinsics.areEqual(this.LIZ, c0xfy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xfy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xfy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0xfy.LIZLLL) && Intrinsics.areEqual(this.LJ, c0xfy.LJ) && Intrinsics.areEqual(this.LJFF, c0xfy.LJFF) && Intrinsics.areEqual(this.LJI, c0xfy.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C849850XFk c849850XFk = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c849850XFk == null ? 0 : c849850XFk.hashCode())) * 31;
        List<C849850XFk> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C0XPC c0xpc = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0xpc == null ? 0 : c0xpc.hashCode())) * 31;
        C829490WZc c829490WZc = this.LJ;
        int iHashCode5 = (iHashCode4 + (c829490WZc == null ? 0 : c829490WZc.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        C0XHP c0xhp = this.LJI;
        return iHashCode6 + (c0xhp != null ? c0xhp.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombineCellData(subTitle=");
        sb.append(this.LIZ);
        sb.append(", firstPageModule=");
        sb.append(this.LIZIZ);
        sb.append(", firstPageModules=");
        sb.append(this.LIZJ);
        sb.append(", morePageModule=");
        sb.append(this.LIZLLL);
        sb.append(", uiConfig=");
        sb.append(this.LJ);
        sb.append(", diffComponent=");
        sb.append(this.LJFF);
        sb.append(", settingPageItem=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C849850XFk LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C849850XFk> LIZJ() {
        return this.LIZJ;
    }

    public final C0XPC LIZLLL() {
        return this.LIZLLL;
    }

    public final C0XHP LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final C829490WZc LJI() {
        return this.LJ;
    }

    public C0XFY() {
        this(null, null, null, null, null, Boolean.TRUE, null);
    }

    public static C0XFY LIZ(C0XFY c0xfy, List list) {
        return new C0XFY(c0xfy.LIZ, c0xfy.LIZIZ, list, c0xfy.LIZLLL, c0xfy.LJ, c0xfy.LJFF, c0xfy.LJI);
    }

    public C0XFY(String str, C849850XFk c849850XFk, List<C849850XFk> list, C0XPC c0xpc, C829490WZc c829490WZc, Boolean bool, C0XHP c0xhp) {
        this.LIZ = str;
        this.LIZIZ = c849850XFk;
        this.LIZJ = list;
        this.LIZLLL = c0xpc;
        this.LJ = c829490WZc;
        this.LJFF = bool;
        this.LJI = c0xhp;
    }
}
