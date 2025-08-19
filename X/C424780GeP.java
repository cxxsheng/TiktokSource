package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424780GeP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("album_page_show_tag")
    public final boolean LIZIZ;

    @SerializedName("search_result_page_show_tag")
    public final boolean LIZJ;

    @SerializedName("max_tag_count")
    public final int LIZLLL;

    @SerializedName("search_bar_scan_limit")
    public final int LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C424780GeP) {
            return CheckNpe.checkEqual(((C424780GeP) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaterialFollowupAlbumRecommendConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C424780GeP() {
        this(false, false, false, 10, 5000);
    }

    public C424780GeP(boolean z, boolean z2, boolean z3, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
