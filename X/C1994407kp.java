package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1994407kp {

    @SerializedName("enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1994407kp) {
            return CheckNpe.checkEqual(((C1994407kp) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMContinuesChatPushGuideExpConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1994407kp() {
        this(false);
    }

    public C1994407kp(boolean z) {
        this.LIZ = z;
    }
}
