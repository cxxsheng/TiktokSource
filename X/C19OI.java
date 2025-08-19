package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OI {
    public final long LIZ;
    public final Runnable LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19OI) {
            return CheckNpe.checkEqual(((C19OI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeRecordV2:%s,%s", LIZ());
    }

    public C19OI(long j, C19OC itemCompleteCallback) {
        Intrinsics.checkNotNullParameter(itemCompleteCallback, "itemCompleteCallback");
        this.LIZ = j;
        this.LIZIZ = itemCompleteCallback;
    }
}
