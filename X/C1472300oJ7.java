package X;

import android.text.format.DateUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472300oJ7 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        Long lLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_LAST_SHOW_OPEN_EXPLAIN_CARD_BUBBLE_TIME.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNull(lLIZ);
        if (jCurrentTimeMillis - lLIZ.longValue() >= 7 * TimeUnit.DAYS.toMillis(1L)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer numLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_OPEN_EXPLAIN_CARD_NOTICE_COUNT.LIZ();
        Long lLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_LAST_SHOW_OPEN_EXPLAIN_CARD_NOTICE_TIME.LIZ();
        if (numLIZ.intValue() < 3) {
            Intrinsics.checkNotNull(lLIZ);
            if (!DateUtils.isToday(lLIZ.longValue())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
