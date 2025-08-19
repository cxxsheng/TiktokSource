package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0iCV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237560iCV {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final long LIZJ;
    public final long LIZLLL = 0;
    public long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1237560iCV) {
            return CheckNpe.checkEqual(((C1237560iCV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiControlHolder$PerfEvent:%s,%s,%s,%s,%s", LIZ());
    }

    public C1237560iCV(JSONObject jSONObject, JSONObject jSONObject2, long j, long j2) {
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
        this.LIZJ = j;
        this.LJ = j2;
    }
}
