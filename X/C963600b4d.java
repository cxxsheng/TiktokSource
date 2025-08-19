package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963600b4d {
    public final Runnable LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963600b4d) {
            return CheckNpe.checkEqual(((C963600b4d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QueueTask:%s,%s", LIZ());
    }

    public C963600b4d(long j, Runnable taskItem) {
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        this.LIZ = taskItem;
        this.LIZIZ = j;
    }
}
