package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407850FsC {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final List<C1920630zyE> LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C407850FsC) {
            return CheckNpe.checkEqual(((C407850FsC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChangeChildStatusBean:%s,%s,%s,%s,%s", LIZ());
    }

    public C407850FsC(List list, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = jCurrentTimeMillis;
        this.LIZLLL = list;
        this.LJ = i;
    }
}
