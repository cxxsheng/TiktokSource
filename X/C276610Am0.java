package X;

import android.os.SystemClock;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Am0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276610Am0 {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow"});
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static Runnable LIZLLL;

    public static void LIZIZ() {
        Runnable runnable;
        if (LIZJ && (runnable = LIZLLL) != null) {
            runnable.run();
        }
        LIZJ = false;
        LIZLLL = null;
    }

    public static long LIZ() {
        Long lLIZ = LivePluginProperties.LIVE_DRAWER_ENTRANCE_FOLLOW_TIME.LIZ();
        long jLongValue = C276620Am1.LIZ.getValue().longValue() * 1000;
        int iIntValue = new SSettingKey<Integer>() { // from class: X.04U4
        }.getValue().intValue() * 1000 * 60 * 60;
        if (lLIZ != null && lLIZ.longValue() == 0) {
            return jLongValue;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNull(lLIZ);
        if (jElapsedRealtime - lLIZ.longValue() >= iIntValue) {
            return jLongValue;
        }
        return jLongValue - (SystemClock.elapsedRealtime() - lLIZ.longValue());
    }
}
