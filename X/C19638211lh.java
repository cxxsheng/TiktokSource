package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19638211lh {

    @SerializedName("header")
    public final C19650911nk LIZ;

    @SerializedName("use_new_top_area")
    public final Boolean LIZIZ;

    @SerializedName("use_new_tab")
    public final Boolean LIZJ;

    @SerializedName("use_new_convert_area")
    public final Boolean LIZLLL;

    @SerializedName("is_new_header_section")
    public final Boolean LJ;

    @SerializedName("support_download_while_play")
    public Boolean LJFF;

    @SerializedName("support_map_play")
    public Boolean LJI;

    @SerializedName("half_header")
    public final C19650911nk LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19638211lh)) {
            return false;
        }
        C19638211lh c19638211lh = (C19638211lh) obj;
        return Intrinsics.areEqual(this.LIZ, c19638211lh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19638211lh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19638211lh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19638211lh.LIZLLL) && Intrinsics.areEqual(this.LJ, c19638211lh.LJ) && Intrinsics.areEqual(this.LJFF, c19638211lh.LJFF) && Intrinsics.areEqual(this.LJI, c19638211lh.LJI) && Intrinsics.areEqual(this.LJII, c19638211lh.LJII);
    }

    public final int hashCode() {
        C19650911nk c19650911nk = this.LIZ;
        int iHashCode = (c19650911nk == null ? 0 : c19650911nk.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        C19650911nk c19650911nk2 = this.LJII;
        return iHashCode7 + (c19650911nk2 != null ? c19650911nk2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailCommonStyleInfo(header=");
        sb.append(this.LIZ);
        sb.append(", isUseGameInfoV4=");
        sb.append(this.LIZIZ);
        sb.append(", isUseNewTab=");
        sb.append(this.LIZJ);
        sb.append(", isUseNewConvertArea=");
        sb.append(this.LIZLLL);
        sb.append(", isUseNewHeaderSection=");
        sb.append(this.LJ);
        sb.append(", supportDownloadWhilePlay=");
        sb.append(this.LJFF);
        sb.append(", supportMapPlay=");
        sb.append(this.LJI);
        sb.append(", halfHeader=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19650911nk LIZ() {
        return this.LJII;
    }

    public final C19650911nk LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LJFF;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public final Boolean LJFF() {
        return this.LIZLLL;
    }

    public final Boolean LJI() {
        return this.LJ;
    }

    public final Boolean LJII() {
        return this.LIZJ;
    }

    public C19638211lh() {
        this(null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null);
    }

    public final boolean LJIIIIZZ() {
        C19650911nk c19650911nk = this.LIZ;
        if ((c19650911nk == null || c19650911nk.LIZJ() == 0 || this.LIZ.LIZJ() == 1) && !Intrinsics.areEqual(this.LJ, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public C19638211lh(C19650911nk c19650911nk, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, C19650911nk c19650911nk2) {
        this.LIZ = c19650911nk;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = bool4;
        this.LJFF = bool5;
        this.LJI = bool6;
        this.LJII = c19650911nk2;
    }
}
