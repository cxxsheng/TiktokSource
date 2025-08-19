package X;

import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CB, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CB {
    public final C17BP LIZ;
    public final ILinkMicBattleFinishMessage LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17CB) {
            return CheckNpe.checkEqual(((C17CB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BattleFinishToPenalMsg:%s,%s", LIZ());
    }

    public C17CB(C17BP penalInfo, ILinkMicBattleFinishMessage message) {
        Intrinsics.checkNotNullParameter(penalInfo, "penalInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = penalInfo;
        this.LIZIZ = message;
    }
}
