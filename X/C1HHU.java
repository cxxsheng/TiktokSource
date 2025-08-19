package X;

import com.ss.android.ugc.aweme.closefriends.notes.bubble.StrategyID;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHU, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHU {
    public final C2024307pe LIZ;
    public final StrategyID LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1HHU() {
        this(null, 0 == true ? 1 : 0, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1HHU) {
            return CheckNpe.checkEqual(((C1HHU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleUpdateState:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1HHU(C2024307pe c2024307pe, StrategyID strategyID, int i) {
        this((i & 1) != 0 ? new C2024307pe(0) : c2024307pe, (i & 2) != 0 ? StrategyID.UNKNOWN : strategyID, false, 0L);
    }

    public C1HHU(C2024307pe content, StrategyID type, boolean z, long j) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = content;
        this.LIZIZ = type;
        this.LIZJ = z;
        this.LIZLLL = j;
    }
}
