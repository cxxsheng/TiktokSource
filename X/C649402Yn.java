package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649402Yn {
    public final String LIZ;
    public final Set<Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C649402Yn) {
            return CheckNpe.checkEqual(((C649402Yn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ADChargeReqIdRecord:%s,%s", LIZ());
    }

    public C649402Yn(String reqId, Set<Integer> unlockedEpisodes) {
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(unlockedEpisodes, "unlockedEpisodes");
        this.LIZ = reqId;
        this.LIZIZ = unlockedEpisodes;
    }
}
