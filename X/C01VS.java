package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01VS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01VS {
    public String LIZ;
    public final Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01VS) {
            return CheckNpe.checkEqual(((C01VS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RealState:%s,%s", LIZ());
    }

    public C01VS(Map state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = "";
        this.LIZIZ = state;
    }
}
