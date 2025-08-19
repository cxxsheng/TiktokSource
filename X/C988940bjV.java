package X;

import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988940bjV {
    public final double LIZ;
    public final int LIZIZ;
    public final NearbyFeedStyle LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C988940bjV) {
            return CheckNpe.checkEqual(((C988940bjV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiamondUpdateEvent:%s,%s,%s,%s", LIZ());
    }

    public C988940bjV(double d, int i, NearbyFeedStyle requestMode, int i2) {
        Intrinsics.checkNotNullParameter(requestMode, "requestMode");
        this.LIZ = d;
        this.LIZIZ = i;
        this.LIZJ = requestMode;
        this.LIZLLL = i2;
    }
}
