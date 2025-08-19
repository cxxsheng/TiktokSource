package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.IMFlameTimeZoneChange;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* renamed from: X.15Tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20568815Tv {
    public static final long LIZ() {
        return LIZIZ(C1737530vCu.LIZJ());
    }

    public static final long LIZIZ(long j) {
        long rawOffset;
        Lazy lazy = IMFlameTimeZoneChange.LIZ;
        if (((Number) IMFlameTimeZoneChange.LIZ.getValue()).intValue() == 1) {
            rawOffset = 28800;
        } else {
            rawOffset = TimeZone.getTimeZone("Asia/Shanghai").getRawOffset() / 1000;
        }
        return (j + rawOffset) / TimeUnit.DAYS.toSeconds(1L);
    }
}
