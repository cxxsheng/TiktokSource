package X;

import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335121GLz {
    public final long LIZ;
    public final LiveLocalLifeRoomInfo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2335121GLz) {
            return CheckNpe.checkEqual(((C2335121GLz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtremePreloadParams:%s,%s", LIZ());
    }

    public C2335121GLz(LiveLocalLifeRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = 0L;
        this.LIZIZ = roomInfo;
    }
}
