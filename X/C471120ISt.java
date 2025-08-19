package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471120ISt {

    @SerializedName("gmcp_feed_single_game_evaluation_star_window_show_times")
    public final int LIZ;

    @SerializedName("gmcp_personal_homepage_evaluation_star_window_show_times")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471120ISt) {
            return CheckNpe.checkEqual(((C471120ISt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GmcpWindowLimitsTimesConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C471120ISt() {
        this(3, 3);
    }

    public C471120ISt(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
