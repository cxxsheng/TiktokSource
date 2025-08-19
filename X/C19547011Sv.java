package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11Sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19547011Sv {

    @SerializedName("install_guide_enable")
    public final boolean LIZ;

    @SerializedName("jump_install_page_label_milliseconds")
    public final long LIZIZ;

    @SerializedName("show_install_guide_delay_milliseconds")
    public final long LIZJ;

    @SerializedName("install_guide_banner_interval")
    public final long LIZLLL;

    @SerializedName("install_guide_banner_loop")
    public final boolean LJ;

    @SerializedName("has_permission_dialog_frequency")
    public final boolean LJFF;

    @SerializedName("install_intercept_enable")
    public final boolean LJI;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19547011Sv) {
            return CheckNpe.checkEqual(((C19547011Sv) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstallGuideConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public C19547011Sv() {
        this(true, 2000L, 1000L, 5000L, true, true, true);
    }

    public C19547011Sv(boolean z, long j, long j2, long j3, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
    }
}
