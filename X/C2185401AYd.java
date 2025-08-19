package X;

import com.ss.android.ugc.aweme.fund.redpacket.def.VideoRedPacketStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185401AYd {
    public final String LIZ;
    public final VideoRedPacketStatus LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2185401AYd) {
            return CheckNpe.checkEqual(((C2185401AYd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketReceiveEvent:%s,%s,%s", LIZ());
    }

    public C2185401AYd(String videoItemId, VideoRedPacketStatus status, long j) {
        Intrinsics.checkNotNullParameter(videoItemId, "videoItemId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = videoItemId;
        this.LIZIZ = status;
        this.LIZJ = j;
    }
}
