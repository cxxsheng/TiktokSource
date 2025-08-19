package X;

import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CC, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CC {
    public final C17CU LIZ;
    public final ILinkMicBattleMessage LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17CC) {
            return CheckNpe.checkEqual(((C17CC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BattleOpenMsg:%s,%s", LIZ());
    }

    public C17CC(C17CU pkInfo, ILinkMicBattleMessage message) {
        Intrinsics.checkNotNullParameter(pkInfo, "pkInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = pkInfo;
        this.LIZIZ = message;
    }
}
