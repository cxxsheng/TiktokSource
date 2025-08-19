package X;

import com.bytedance.android.live.broadcast.api.interacttools.InteractTool;
import com.bytedance.android.live.broadcast.api.interacttools.InteractToolStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430550nDm {
    public final InteractTool LIZ;
    public final InteractToolStatus LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1430550nDm) {
            return CheckNpe.checkEqual(((C1430550nDm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractToolStatusChangeEvent:%s,%s", LIZ());
    }

    public C1430550nDm(InteractTool interactTool, InteractToolStatus status) {
        Intrinsics.checkNotNullParameter(interactTool, "interactTool");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = interactTool;
        this.LIZIZ = status;
    }
}
