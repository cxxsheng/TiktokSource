package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897730Z3o {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C897730Z3o) {
            return CheckNpe.checkEqual(((C897730Z3o) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchCanvasOperationHandleExtra:%s,%s", LIZ());
    }

    public C897730Z3o(String fromId, String toId) {
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        Intrinsics.checkNotNullParameter(toId, "toId");
        this.LIZ = fromId;
        this.LIZIZ = toId;
    }
}
