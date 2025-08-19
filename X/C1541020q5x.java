package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541020q5x {

    @SerializedName("enable_sif_monitor")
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

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541020q5x) {
            return CheckNpe.checkEqual(((C1541020q5x) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SifSelfSettings:%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public C1541020q5x() {
        this(false, true, true, false, false, false, 0, false);
    }

    public C1541020q5x(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = i;
        this.LJII = z7;
    }
}
