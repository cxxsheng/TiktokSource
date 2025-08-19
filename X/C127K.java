package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.127K, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127K extends AnonymousClass1285 {
    public final C197422125x LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QueueState$Queueing:%s", this.LIZ);
    }

    public C127K(C197422125x instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.LIZ = instance;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C127K)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C127K) obj).LIZ}, new Object[]{this.LIZ});
    }
}
