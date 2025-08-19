package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021990cao {
    public final C1021060cZJ LIZ;
    public final AbstractC1022140cb3 LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1021990cao) {
            return CheckNpe.checkEqual(((C1021990cao) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgReachBubbleDelayShowData:%s,%s,%s", LIZ());
    }

    public C1021990cao(C1021060cZJ entity, AbstractC1022140cb3 blockInfo, long j) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(blockInfo, "blockInfo");
        this.LIZ = entity;
        this.LIZIZ = blockInfo;
        this.LIZJ = j;
    }
}
