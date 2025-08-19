package X;

import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.livesdk.interactivity.medialink.ui.player.utils.LiveType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21047517Hy {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final LiveType LIZJ;
    public final DeviceType LIZLLL;
    public final DataCenter LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21047517Hy) {
            return CheckNpe.checkEqual(((C21047517Hy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaLayoutCreatorParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C21047517Hy(boolean z, boolean z2, LiveType liveType, DeviceType deviceType, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = liveType;
        this.LIZLLL = deviceType;
        this.LJ = dataCenter;
    }
}
