package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541010q5w {

    @SerializedName("enable_rifle_monitor")
    public final boolean LIZ;

    @SerializedName("enable_geckox_v4")
    public final boolean LIZIZ;

    @SerializedName("enable_geckox_init_update")
    public final boolean LIZJ;

    @SerializedName("disable_storage_manager")
    public final boolean LIZLLL;

    @SerializedName("enable_xbridge_v3")
    public final boolean LJ;

    @SerializedName("enable_web_xbridge_v3")
    public final boolean LJFF;

    @SerializedName("context_provider_register_option")
    public final int LJI;

    @SerializedName("adjust_input_mode")
    public final boolean LJII;

    @SerializedName("disable_header_touch_event")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_app_link")
    public final boolean LJIIIZ;

    public final Object[] LJIIJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541010q5w) {
            return CheckNpe.checkEqual(((C1541010q5w) obj).LJIIJ(), LJIIJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RifleSelfSettings:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJ());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LJ;
    }

    public final boolean LJIIIZ() {
        return this.LJII;
    }

    public C1541010q5w() {
        this(false, true, true, false, false, false, 0, false, false, true);
    }

    public C1541010q5w(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, boolean z8, boolean z9) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = i;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = z9;
    }
}
