package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779650UbQ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("single_rec_user_pager_view_fix_enable")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779650UbQ) {
            return CheckNpe.checkEqual(((C779650UbQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadCoreSceneSplitScreenFixConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C779650UbQ() {
        this(false, false);
    }

    public C779650UbQ(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
