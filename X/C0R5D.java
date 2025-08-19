package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R5D, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R5D {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public C0R5D() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0R5D) {
            return CheckNpe.checkEqual(((C0R5D) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordLog:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C0R5D(int i) {
        this(0L, 0L, "");
    }

    public C0R5D(long j, long j2, String goNextReason) {
        Intrinsics.checkNotNullParameter(goNextReason, "goNextReason");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = goNextReason;
    }

    public static C0R5D LIZ(C0R5D c0r5d, long j, long j2, String str, int i) {
        String goNextReason = str;
        long j3 = j2;
        long j4 = j;
        if ((i & 1) != 0) {
            j4 = c0r5d.LIZ;
        }
        if ((i & 2) != 0) {
            j3 = c0r5d.LIZIZ;
        }
        if ((i & 4) != 0) {
            goNextReason = c0r5d.LIZJ;
        }
        c0r5d.getClass();
        Intrinsics.checkNotNullParameter(goNextReason, "goNextReason");
        return new C0R5D(j4, j3, goNextReason);
    }
}
