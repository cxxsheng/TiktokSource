package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRC, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRC {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LRC) {
            return CheckNpe.checkEqual(((C0LRC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageRecallEvent:%s,%s", LIZ());
    }

    public C0LRC(String uuid, long j) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = uuid;
        this.LIZIZ = j;
    }
}
