package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671890tV2 {

    @SerializedName("mix_support_speed_inherit")
    public boolean LIZ;

    @SerializedName("user_profile_support_speed_inherit")
    public boolean LIZIZ;

    @SerializedName("full_support_speed_inherit")
    public boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1671890tV2) {
            return CheckNpe.checkEqual(((C1671890tV2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlaySpeedInheritExperienceOpt$PlaySpeedInheritExpConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1671890tV2() {
        this(false, false, false);
    }

    public C1671890tV2(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
