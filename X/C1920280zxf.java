package X;

import com.bytedance.android.live.profit.scoreboard.dto.CounterConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920280zxf {
    public final CounterConfig LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920280zxf) {
            return CheckNpe.checkEqual(((C1920280zxf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s,%s", LIZ());
    }

    public C1920280zxf(CounterConfig counterConfig, int i, long j) {
        Intrinsics.checkNotNullParameter(counterConfig, "counterConfig");
        this.LIZ = counterConfig;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
