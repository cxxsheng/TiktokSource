package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y8A, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y8A {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Y8A) {
            return CheckNpe.checkEqual(((C0Y8A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenSearchLiveCardEvent:%s,%s,%s,%s", LIZ());
    }

    public C0Y8A(String awemeId, String type, JSONObject params, JSONObject log) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(log, "log");
        this.LIZ = awemeId;
        this.LIZIZ = type;
        this.LIZJ = params;
        this.LIZLLL = log;
    }
}
