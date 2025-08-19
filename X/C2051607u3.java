package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07u3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2051607u3 {

    @SerializedName("coupon_icon_enabled")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2051607u3) {
            return CheckNpe.checkEqual(((C2051607u3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletStickyBottomAnimationConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C2051607u3() {
        this(false);
    }

    public C2051607u3(boolean z) {
        this.LIZ = z;
    }
}
