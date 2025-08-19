package X;

import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928660aAH {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final LongPressNotInterestingReason LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C928660aAH) {
            return CheckNpe.checkEqual(((C928660aAH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongPressNotInterestingReasonWrapper:%s,%s,%s,%s", LIZ());
    }

    public C928660aAH(int i, String desString, int i2, LongPressNotInterestingReason reason) {
        Intrinsics.checkNotNullParameter(desString, "desString");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = i;
        this.LIZIZ = desString;
        this.LIZJ = i2;
        this.LIZLLL = reason;
    }
}
