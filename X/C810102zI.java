package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C810102zI {
    public final List<C412101cC> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkPrefetchConfig:%s", this.LIZ);
    }

    public C810102zI(List<C412101cC> requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.LIZ = requests;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C810102zI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C810102zI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
