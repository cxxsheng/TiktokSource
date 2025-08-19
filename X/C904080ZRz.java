package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904080ZRz {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C904080ZRz) {
            return CheckNpe.checkEqual(((C904080ZRz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackSession:%s,%s", LIZ());
    }

    public C904080ZRz() {
        this(0L, "0");
    }

    public C904080ZRz(long j, String roomOwnerId) {
        Intrinsics.checkNotNullParameter(roomOwnerId, "roomOwnerId");
        this.LIZ = j;
        this.LIZIZ = roomOwnerId;
        this.LIZJ = Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), roomOwnerId);
    }
}
