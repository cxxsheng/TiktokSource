package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWM, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWM {
    public C0TWP LIZ;
    public final C0TWN LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TWM) {
            return CheckNpe.checkEqual(((C0TWM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArrowTask:%s,%s", LIZ());
    }

    public C0TWM(C0TWV status, C0TWN urs) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(urs, "urs");
        this.LIZ = status;
        this.LIZIZ = urs;
    }
}
