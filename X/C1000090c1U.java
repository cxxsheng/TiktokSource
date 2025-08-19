package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c1U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000090c1U {
    public final C1000110c1W LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFeedPlayCompletedFirstEvent:%s", this.LIZ);
    }

    public C1000090c1U(C1000110c1W param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1000090c1U)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1000090c1U) obj).LIZ}, new Object[]{this.LIZ});
    }
}
