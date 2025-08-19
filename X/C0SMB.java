package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SMB, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SMB {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SMB) {
            return CheckNpe.checkEqual(((C0SMB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnDoneParams:%s,%s", LIZ());
    }

    public C0SMB(long j, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = j;
        this.LIZIZ = action;
    }
}
