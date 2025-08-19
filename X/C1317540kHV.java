package X;

import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.0kHV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317540kHV {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1317540kHV) {
            return CheckNpe.checkEqual(((C1317540kHV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnTimeVideoRuleConfig:%s,%s", LIZ());
    }

    public final LongRange LIZIZ(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int i = (this.LIZ * 10000) + this.LIZIZ;
        Platform.LIZ.getClass();
        LongRange longRangeLIZ = Platform.LIZ(date, i);
        if (longRangeLIZ.getFirst() < date.getTime()) {
            long first = longRangeLIZ.getFirst();
            long last = longRangeLIZ.getLast();
            long time = date.getTime();
            if (first > time || time > last) {
                long millis = TimeUnit.DAYS.toMillis(1L);
                return new LongRange(longRangeLIZ.getFirst() + millis, longRangeLIZ.getLast() + millis);
            }
        }
        return longRangeLIZ;
    }

    public C1317540kHV(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
