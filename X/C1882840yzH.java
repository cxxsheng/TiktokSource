package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882840yzH {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882840yzH) {
            return CheckNpe.checkEqual(((C1882840yzH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentPerformanceRecord:%s,%s,%s,%s,%s", LIZ());
    }

    public C1882840yzH(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.LIZ = componentName;
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LJ = -1L;
    }
}
