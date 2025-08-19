package X;

import com.bytedance.android.live.revenuelink.usercenter.ListUpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920220zxZ {
    public final ListUpdateType LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final long LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Long.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920220zxZ) {
            return CheckNpe.checkEqual(((C1920220zxZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorLinkUserCenterV2$RefreshInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1920220zxZ(ListUpdateType type, String extra, int i, String linkType, String logId, long j, int i2) {
        extra = (i2 & 2) != 0 ? "" : extra;
        i = (i2 & 4) != 0 ? 0 : i;
        logId = (i2 & 16) != 0 ? "" : logId;
        j = (i2 & 32) != 0 ? 0L : j;
        long jCurrentTimeMillis = (i2 & 64) != 0 ? System.currentTimeMillis() : 0L;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(logId, "logId");
        this.LIZ = type;
        this.LIZIZ = extra;
        this.LIZJ = i;
        this.LIZLLL = linkType;
        this.LJ = logId;
        this.LJFF = j;
        this.LJI = jCurrentTimeMillis;
    }
}
