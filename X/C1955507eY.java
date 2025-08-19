package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1955507eY {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1955507eY) {
            return CheckNpe.checkEqual(((C1955507eY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelLinkReportModel:%s,%s,%s", LIZ());
    }

    public C1955507eY(long j, String channelOwnerUserId, String channelOwnerSecUserId) {
        Intrinsics.checkNotNullParameter(channelOwnerUserId, "channelOwnerUserId");
        Intrinsics.checkNotNullParameter(channelOwnerSecUserId, "channelOwnerSecUserId");
        this.LIZ = j;
        this.LIZIZ = channelOwnerUserId;
        this.LIZJ = channelOwnerSecUserId;
    }
}
