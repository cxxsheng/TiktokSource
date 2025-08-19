package X;

import com.ss.android.ugc.aweme.feed.lpp2fastspeed.LPPToFastSpeedHelper$fastSpeedTriggerConfig$1;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669300tQr {
    public final String LIZ;
    public final InterfaceC1669370tQy LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public boolean LJFF;
    public String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1669300tQr) {
            return CheckNpe.checkEqual(((C1669300tQr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedLongPressFastSpeedTriggerConfig:%s,%s", LIZ());
    }

    public C1669300tQr(LPPToFastSpeedHelper$fastSpeedTriggerConfig$1 fastSpeedCallBack) {
        Intrinsics.checkNotNullParameter(fastSpeedCallBack, "fastSpeedCallBack");
        this.LIZ = "LongPressPanel";
        this.LIZIZ = fastSpeedCallBack;
    }
}
