package X;

import com.bytedance.android.live.profit.redpacket.RedPacketAction;
import com.bytedance.android.live.profit.redpacket.RedPacketState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21074217Sf {
    public final RedPacketState LIZ;
    public final RedPacketAction LIZIZ;
    public final RedPacketState LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21074217Sf) {
            return CheckNpe.checkEqual(((C21074217Sf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateChangeEvent:%s,%s,%s", LIZ());
    }

    public C21074217Sf(RedPacketState from, RedPacketAction action, RedPacketState to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = from;
        this.LIZIZ = action;
        this.LIZJ = to;
    }
}
