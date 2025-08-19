package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344980kzl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("search_bar_scan_limit")
    public final int LIZIZ;

    @SerializedName("enable_search")
    public final boolean LIZJ;

    @SerializedName("album_page_show_tag")
    public final boolean LIZLLL;

    @SerializedName("search_page_show_tag_title")
    public final String LJ;

    @SerializedName("pre_split")
    public final boolean LJFF;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C1344980kzl() {
        this(false, -1, false, false, "相关搜索", true);
    }

    public C1344980kzl(boolean z, int i, boolean z2, boolean z3, String searchPageShowTagTitle, boolean z4) {
        Intrinsics.checkNotNullParameter(searchPageShowTagTitle, "searchPageShowTagTitle");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = searchPageShowTagTitle;
        this.LJFF = z4;
    }
}
