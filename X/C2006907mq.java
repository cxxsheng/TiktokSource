package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2006907mq {

    @SerializedName("live_expand_criteria")
    public final int LIZ;

    @SerializedName("live_shrink_criteria")
    public final int LIZIZ;

    @SerializedName("skylight_unfold_criteria")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2006907mq) {
            return CheckNpe.checkEqual(((C2006907mq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowSkyLightDynCtrlSetting$SkyLightDynCtrlConfig:%s,%s,%s", LIZ());
    }

    public C2006907mq() {
        this(7, 7, 7);
    }

    public C2006907mq(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
