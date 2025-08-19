package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationAction;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12OJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OJ {
    public static LunaNotificationType LIZ = LunaNotificationType.COLD_START_DOWNLOAD;
    public static long LIZIZ = -1;
    public static LunaNotificationAction LIZJ = LunaNotificationAction.NONE;
    public static boolean LIZLLL;

    public static void LIZ(LunaNotificationAction clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        LIZJ = clickAction;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(Long.valueOf(System.currentTimeMillis()), "luna_install_notification_click_time");
        LIZIZ = jCurrentTimeMillis - ((Number) MusicKVUtils.LIZLLL("luna_install_notification_show_time", Long.valueOf(jCurrentTimeMillis))).longValue();
    }
}
