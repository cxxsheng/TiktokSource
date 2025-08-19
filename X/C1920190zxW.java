package X;

import com.bytedance.android.live.anchorlink.usercenter.ListUpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920190zxW {
    public final ListUpdateType LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final long LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Long.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920190zxW) {
            return CheckNpe.checkEqual(((C1920190zxW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorLinkUserCenter$RefreshInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1920190zxW(ListUpdateType type, String extra, int i, String logId, long j, int i2) {
        extra = (i2 & 2) != 0 ? "" : extra;
        i = (i2 & 4) != 0 ? 0 : i;
        logId = (i2 & 8) != 0 ? "" : logId;
        j = (i2 & 16) != 0 ? 0L : j;
        long jCurrentTimeMillis = (i2 & 32) != 0 ? System.currentTimeMillis() : 0L;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(logId, "logId");
        this.LIZ = type;
        this.LIZIZ = extra;
        this.LIZJ = i;
        this.LIZLLL = logId;
        this.LJ = j;
        this.LJFF = jCurrentTimeMillis;
    }
}
