package X;

import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334781GKr {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final StageType LIZLLL;
    public final long LJ;
    public boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2334781GKr) {
            return CheckNpe.checkEqual(((C2334781GKr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MetricManager$Stage:%s,%s,%s,%s", LIZ());
    }

    public C2334781GKr(String name, long j, long j2, StageType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = name;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = type;
        this.LJ = j - j2;
    }
}
