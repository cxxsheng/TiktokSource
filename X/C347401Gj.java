package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C347401Gj {

    @SerializedName("hitBonus")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C347401Gj) {
            return CheckNpe.checkEqual(((C347401Gj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SurpriseBonusFromRedPacketLynx:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C347401Gj(boolean z) {
        this.LIZ = z;
    }
}
