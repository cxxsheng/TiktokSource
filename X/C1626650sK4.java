package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626650sK4 {
    public final RoomBorderInfo.StaticBorderInfo LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1626650sK4) {
            return CheckNpe.checkEqual(((C1626650sK4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StaticBorderModel:%s,%s", LIZ());
    }

    public C1626650sK4(RoomBorderInfo.StaticBorderInfo staticBorderInfo, long j) {
        Intrinsics.checkNotNullParameter(staticBorderInfo, "staticBorderInfo");
        this.LIZ = staticBorderInfo;
        this.LIZIZ = j;
    }
}
