package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968650bCm implements InterfaceC968640bCl {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968650bCm) {
            return CheckNpe.checkEqual(((C968650bCm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzComponentActionLog:%s,%s,%s,%s", LIZ());
    }

    public C968650bCm(boolean z, String componentId, String action, String cause) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.LIZ = z;
        this.LIZIZ = componentId;
        this.LIZJ = action;
        this.LIZLLL = cause;
    }
}
