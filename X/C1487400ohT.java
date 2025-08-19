package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487400ohT {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1487400ohT) {
            return CheckNpe.checkEqual(((C1487400ohT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkSecurityMonitor$SecurityMonitorInfo:%s,%s,%s,%s", LIZ());
    }

    public C1487400ohT(String biz, String sense, String timeStamp, Map params) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        this.LIZ = biz;
        this.LIZIZ = sense;
        this.LIZJ = params;
        this.LIZLLL = timeStamp;
    }
}
