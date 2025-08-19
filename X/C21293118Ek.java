package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21293118Ek {

    @SerializedName("edit_timestamp")
    public final Long LIZ;

    @SerializedName("is_edited_tabs")
    public final Boolean LIZIZ;

    @SerializedName("is_edited_bottom_tabs")
    public final Boolean LIZJ;

    @SerializedName("tabs")
    public final List<C1BOY> LIZLLL;

    @SerializedName("showing_tabs")
    public final List<C1BOY> LJ;

    @SerializedName("user_tabs")
    public final List<C1BOY> LJFF;

    @SerializedName("edit_pre_tabs")
    public final List<C1BOY> LJI;

    @SerializedName("edit_types")
    public final List<String> LJII;

    @SerializedName("bottom_2_edit_replace_tab")
    public final String LJIIIIZZ;

    @SerializedName("im_plus_refactor")
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21293118Ek)) {
            return false;
        }
        C21293118Ek c21293118Ek = (C21293118Ek) obj;
        return Intrinsics.areEqual(this.LIZ, c21293118Ek.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21293118Ek.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21293118Ek.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21293118Ek.LIZLLL) && Intrinsics.areEqual(this.LJ, c21293118Ek.LJ) && Intrinsics.areEqual(this.LJFF, c21293118Ek.LJFF) && Intrinsics.areEqual(this.LJI, c21293118Ek.LJI) && Intrinsics.areEqual(this.LJII, c21293118Ek.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21293118Ek.LJIIIIZZ) && this.LJIIIZ == c21293118Ek.LJIIIZ;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<C1BOY> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<C1BOY> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1BOY> list3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C1BOY> list4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        return ((iHashCode8 + (str != null ? str.hashCode() : 0)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainTabRequestBody(editTimestamp=");
        sb.append(this.LIZ);
        sb.append(", isEditedTabs=");
        sb.append(this.LIZIZ);
        sb.append(", isEditedBottomTabs=");
        sb.append(this.LIZJ);
        sb.append(", tabs=");
        sb.append(this.LIZLLL);
        sb.append(", showingTabs=");
        sb.append(this.LJ);
        sb.append(", userTabs=");
        sb.append(this.LJFF);
        sb.append(", preTabs=");
        sb.append(this.LJI);
        sb.append(", editRecordList=");
        sb.append(this.LJII);
        sb.append(", replaceTab=");
        sb.append(this.LJIIIIZZ);
        sb.append(", imPlusRefactor=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21293118Ek() {
        this(null, null, null, null, null, null, null, null, null, 0);
    }

    public C21293118Ek(Long l, Boolean bool, Boolean bool2, List<C1BOY> list, List<C1BOY> list2, List<C1BOY> list3, List<C1BOY> list4, List<String> list5, String str, int i) {
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = list5;
        this.LJIIIIZZ = str;
        this.LJIIIZ = i;
    }
}
