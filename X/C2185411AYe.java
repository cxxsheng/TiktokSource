package X;

import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model.RedPacketRecvCondition;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185411AYe {
    public final String LIZ;
    public final String LIZIZ;
    public final RedPacketRecvCondition LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2185411AYe) {
            return CheckNpe.checkEqual(((C2185411AYe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketSendEvent:%s,%s,%s", LIZ());
    }

    public C2185411AYe(String videoItemId, String redPacketNo, RedPacketRecvCondition recvCondition) {
        Intrinsics.checkNotNullParameter(videoItemId, "videoItemId");
        Intrinsics.checkNotNullParameter(redPacketNo, "redPacketNo");
        Intrinsics.checkNotNullParameter(recvCondition, "recvCondition");
        this.LIZ = videoItemId;
        this.LIZIZ = redPacketNo;
        this.LIZJ = recvCondition;
    }
}
