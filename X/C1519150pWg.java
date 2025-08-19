package X;

import com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.text.SimpleDateFormat;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519150pWg {
    public final METHOD_TYPE LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final JSONObject LJFF;
    public final METHOD_STATUS LJI;
    public final long LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1519150pWg) {
            return CheckNpe.checkEqual(((C1519150pWg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MethodInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    static {
        new SimpleDateFormat("HH:mm:ss");
    }

    public C1519150pWg(METHOD_TYPE type, long j, String threadName, String methodName, JSONObject jSONObject, JSONObject jSONObject2, METHOD_STATUS status, long j2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = type;
        this.LIZIZ = j;
        this.LIZJ = threadName;
        this.LIZLLL = methodName;
        this.LJ = jSONObject;
        this.LJFF = jSONObject2;
        this.LJI = status;
        this.LJII = j2;
    }
}
