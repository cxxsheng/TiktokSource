package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.setting.TimeSupportIMock;
import kotlin.Deprecated;

/* renamed from: X.0vCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737530vCu {
    public static final long LIZ() {
        return System.currentTimeMillis() + C1745330vPU.LIZ().LIZ();
    }

    public static final long LIZJ() {
        if (((Boolean) TimeSupportIMock.LIZ.getValue()).booleanValue()) {
            return PlatformAbility.LIZIZ.getSpecAct().getServerTime();
        }
        return PlatformAbility.LIZIZ.getNetwork().getServerTime();
    }

    @Deprecated(message = "不够准确，后续使用getSDKServerTimeMs")
    public static final long LIZIZ() {
        if (((Boolean) TimeSupportIMock.LIZ.getValue()).booleanValue()) {
            return PlatformAbility.LIZIZ.getSpecAct().getServerTime() * 1000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(PlatformAbility.LIZIZ.getNetwork().LJIIJ());
        if (Math.abs(jCurrentTimeMillis - lValueOf.longValue()) <= 1000) {
            return jCurrentTimeMillis;
        }
        return lValueOf.longValue();
    }
}
