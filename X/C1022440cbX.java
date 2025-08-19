package X;

import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022440cbX {
    public final RSState LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1022440cbX) {
            return CheckNpe.checkEqual(((C1022440cbX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RSManager$StateRecord:%s,%s,%s,%s", LIZ());
    }

    public C1022440cbX(RSState state, long j, String stateMessage, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(stateMessage, "stateMessage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = state;
        this.LIZIZ = j;
        this.LIZJ = stateMessage;
        this.LIZLLL = extra;
    }
}
