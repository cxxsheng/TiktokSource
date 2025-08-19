package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabSlardarMonitor;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07KZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(String eventName, String extraInfo) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabALoggerMonitor - ");
        sb.append(eventName);
        ALogger.d(StringBuilderCache.release(sb), extraInfo);
    }

    public static void LIZIZ(String key, String value, HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (!map.containsKey(key)) {
                map.put(key, value);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.ut.tab53", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("TabTraceMonitor", e);
        }
    }

    public static void LIZ(int i, long j, String statusMsg, HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        LIZIZ("status_code", String.valueOf(i), map);
        LIZIZ("status", statusMsg, map);
        LIZIZ("duration", String.valueOf(j), map);
    }

    public static void LIZJ(TabSlardarMonitor.Event event, int i, String statusMsg, long j, HashMap map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        LIZ(i, j, statusMsg, map);
        LJ(event.getEventName(), String.valueOf(map));
    }

    public static void LIZLLL(TabTraceMonitor.Event event, int i, String statusMsg, long j, HashMap map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        LIZ(i, j, statusMsg, map);
        LJ(event.getEventType(), String.valueOf(map));
    }
}
