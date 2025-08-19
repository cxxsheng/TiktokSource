package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UOV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UOV {
    public final C157B LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowUpdateEvent:%s", this.LIZ);
    }

    public C0UOV(C157B message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UOV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UOV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
