package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279381E3p {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2279381E3p) {
            return CheckNpe.checkEqual(((C2279381E3p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorAsrManager$AsrResult:%s,%s", LIZ());
    }

    public C2279381E3p(String reqId, String result) {
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = reqId;
        this.LIZIZ = result;
    }
}
