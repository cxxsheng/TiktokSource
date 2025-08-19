package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451450nlU {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;

    public C1451450nlU() {
        this(null, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1451450nlU) {
            return CheckNpe.checkEqual(((C1451450nlU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonData:%s,%s,%s", LIZ());
    }

    public C1451450nlU(JSONObject category, JSONObject extra, int i) {
        JSONObject metric;
        category = (i & 1) != 0 ? new JSONObject() : category;
        if ((i & 2) != 0) {
            metric = new JSONObject();
        } else {
            metric = null;
        }
        extra = (i & 4) != 0 ? new JSONObject() : extra;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = category;
        this.LIZIZ = metric;
        this.LIZJ = extra;
    }
}
