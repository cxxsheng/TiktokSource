package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ept, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380940Ept {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_update_old_imuser")
    public final boolean LIZIZ;

    @SerializedName("im_migrate_uc_enable_clean_old_db")
    public final boolean LIZJ;

    @SerializedName("im_migrate_uc_enable_full_update_old_db_after_value_change")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C380940Ept) {
            return CheckNpe.checkEqual(((C380940Ept) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMContactMigrateUCExperimentsV2$IMContactMigrateUCExperimentsV2Config:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C380940Ept() {
        this(false, false, false, true);
    }

    public C380940Ept(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
