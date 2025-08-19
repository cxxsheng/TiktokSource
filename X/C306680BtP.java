package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306680BtP {
    public final long LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C306680BtP) {
            return CheckNpe.checkEqual(((C306680BtP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeamFightLogUtils$WatchInfo:%s,%s", LIZ());
    }

    public C306680BtP(long j, String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = j;
        this.LIZIZ = stage;
    }
}
