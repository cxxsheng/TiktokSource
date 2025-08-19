package X;

import com.ss.android.ugc.aweme.profile.model.ShowIdentifyAuthInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19285410Qf {
    public final List<ShowIdentifyAuthInfo> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19285410Qf) {
            return CheckNpe.checkEqual(((C19285410Qf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IdentifyInfoMobShowStruct:%s,%s,%s,%s", LIZ());
    }

    public C19285410Qf(List<ShowIdentifyAuthInfo> info, String toUserId, String fromUserId, String enterFrom) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = info;
        this.LIZIZ = toUserId;
        this.LIZJ = fromUserId;
        this.LIZLLL = enterFrom;
    }
}
