package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336860kmf {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("detail_title")
    public final String LIZIZ;

    @SerializedName("fixed_over_refresh")
    public final boolean LIZJ;

    @SerializedName("detail_top_tip_text")
    public final String LIZLLL;

    @SerializedName("show_invalid_toast")
    public final boolean LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C1336860kmf() {
        this(false, "相关音乐", false, "原作品音乐不可用，为你展示更多音乐", false);
    }

    public C1336860kmf(boolean z, String detailTitle, boolean z2, String detailTopTipText, boolean z3) {
        Intrinsics.checkNotNullParameter(detailTitle, "detailTitle");
        Intrinsics.checkNotNullParameter(detailTopTipText, "detailTopTipText");
        this.LIZ = z;
        this.LIZIZ = detailTitle;
        this.LIZJ = z2;
        this.LIZLLL = detailTopTipText;
        this.LJ = z3;
    }
}
