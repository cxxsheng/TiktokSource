package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C670802cp {

    @SerializedName("back_ground_kill_self_enable")
    public final int LIZ;

    @SerializedName("back_ground_kill_filter_client_exp")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C670802cp) {
            return CheckNpe.checkEqual(((C670802cp) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BackGroundSelfKillConfigData:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C670802cp() {
        this(0, 0);
    }

    public C670802cp(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
