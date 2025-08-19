package X;

import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerRecord;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPI, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPI {
    public final List<GameStickerRecord> LIZ;
    public final Set<Integer> LIZIZ;
    public final Set<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZPI) {
            return CheckNpe.checkEqual(((C0ZPI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeiData:%s,%s,%s", LIZ());
    }

    public C0ZPI(List<GameStickerRecord> recordId, Set<Integer> ver, Set<String> displayIds) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(ver, "ver");
        Intrinsics.checkNotNullParameter(displayIds, "displayIds");
        this.LIZ = recordId;
        this.LIZIZ = ver;
        this.LIZJ = displayIds;
    }
}
