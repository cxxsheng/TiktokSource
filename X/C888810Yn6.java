package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888810Yn6 {
    public final String LIZ;
    public long LIZIZ;
    public final JsonObject LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C888810Yn6) {
            return CheckNpe.checkEqual(((C888810Yn6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImpressionData:%s,%s,%s", LIZ());
    }

    public C888810Yn6(long j, JsonObject serverCardLog, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(serverCardLog, "serverCardLog");
        this.LIZ = sessionId;
        this.LIZIZ = j;
        this.LIZJ = serverCardLog;
    }
}
