package X;

import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21079717Ui {
    public final ParticipateStatus LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21079717Ui) {
            return CheckNpe.checkEqual(((C21079717Ui) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalCandidateInfo:%s,%s", LIZ());
    }

    public C21079717Ui(ParticipateStatus localParticipatedStatus, String extra) {
        Intrinsics.checkNotNullParameter(localParticipatedStatus, "localParticipatedStatus");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = localParticipatedStatus;
        this.LIZIZ = extra;
    }
}
