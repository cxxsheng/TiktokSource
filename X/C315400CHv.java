package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315400CHv {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RtsKickOutEvent:%s", this.LIZ);
    }

    public C315400CHv(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = interactId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C315400CHv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C315400CHv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
