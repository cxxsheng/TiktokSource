package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01RS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RS {

    @SerializedName("aweme_homepage_reach_key_groupon_migrate")
    public final boolean LIZ;

    @SerializedName("aweme_homepage_reach_key_groupon_migrate_cold_launch_use_frame")
    public final boolean LIZIZ;

    @SerializedName("pre_verify_disable")
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01RS) {
            return CheckNpe.checkEqual(((C01RS) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgReachGrouponConfig$Config:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C01RS() {
        this(false, false, false);
    }

    public C01RS(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
