package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537510q0I {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1537510q0I) {
            return CheckNpe.checkEqual(((C1537510q0I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ILatchService$LatchJsbPromiseMetric:%s,%s,%s", LIZ());
    }

    public C1537510q0I(JSONObject category, JSONObject metrics, JSONObject extra) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = category;
        this.LIZIZ = metrics;
        this.LIZJ = extra;
    }
}
