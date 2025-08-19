package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748620vUn {

    @SerializedName("im_pre_fetch_achievement_config_single")
    public final boolean LIZ;

    @SerializedName("im_pre_fetch_achievement_config_group")
    public final boolean LIZIZ;

    @SerializedName("im_pre_fetch_invite_config_single")
    public final boolean LIZJ;

    @SerializedName("im_pre_fetch_invite_config_group")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1748620vUn) {
            return CheckNpe.checkEqual(((C1748620vUn) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMPetElfPreFetch:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C1748620vUn() {
        this(true, false, true, false);
    }

    public C1748620vUn(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
