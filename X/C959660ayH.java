package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959660ayH {

    @SerializedName("is_msg_reach_result_mob_launch_timestamp")
    public final boolean LIZ;

    @SerializedName("is_component_show_mob_launch_timestamp")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959660ayH) {
            return CheckNpe.checkEqual(((C959660ayH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgReachFallbackConfig:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C959660ayH() {
        this(true, true);
    }

    public C959660ayH(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
