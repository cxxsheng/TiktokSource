package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.10b1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19317210b1 {

    @SerializedName("filter_black_word")
    public final boolean LIZ;

    @SerializedName("diff_setting_dialog_by_permission_state")
    public final boolean LIZIZ;

    @SerializedName("disable_rec_user_list_insert_contact")
    public final boolean LIZJ;

    @SerializedName("change_contact_list_style")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19317210b1) {
            return CheckNpe.checkEqual(((C19317210b1) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContactRelatedOptimizeConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C19317210b1() {
        this(false, false, false, false);
    }

    public C19317210b1(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
