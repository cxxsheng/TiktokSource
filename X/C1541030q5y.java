package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541030q5y {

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

    @SerializedName("url_ad_id_replace_bundle_ad_id_fix")
    public final boolean LJFF;

    @SerializedName("lynx_fallback_fix")
    public final boolean LJI;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541030q5y) {
            return CheckNpe.checkEqual(((C1541030q5y) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRifleSelfSettings:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public C1541030q5y() {
        this(false, true, true, false, false, true, true);
    }

    public C1541030q5y(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
    }
}
