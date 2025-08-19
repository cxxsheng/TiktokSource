package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084K, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084K {
    public final Map<String, String> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SetStarGraphTaskEvent:%s", this.LIZ);
    }

    public C084K(Map<String, String> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = args;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084K)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C084K) obj).LIZ}, new Object[]{this.LIZ});
    }
}
