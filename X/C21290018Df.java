package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18Df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21290018Df {

    @SerializedName("yellow_dot_max_threshold")
    public final int LIZ;

    @SerializedName("yellow_dot_cold_launch_max_threshold")
    public final int LIZIZ;

    @SerializedName("yellow_dot_showing_count_max_threshold")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21290018Df) {
            return CheckNpe.checkEqual(((C21290018Df) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarTabReduceNumDotSettings$FamiliarTabReduceNumDotSettingsModel:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C21290018Df() {
        this(20, 5, 1);
    }

    public C21290018Df(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
