package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "小程序小游戏融合底座上不再通过 slardar 消费性能相关的数据")
/* renamed from: X.0JGI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JGI {
    public final String LIZ;
    public final long LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JGI) {
            return CheckNpe.checkEqual(((C0JGI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorMetric:%s,%s", LIZ());
    }

    public C0JGI(String uniqueId, long j) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.LIZ = uniqueId;
        this.LIZIZ = j;
        this.LIZJ = 1024.0f;
    }
}
