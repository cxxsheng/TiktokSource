package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309441FLf {
    public static volatile int LIZ;

    public static void LIZLLL(int i, String resourceId, String cycleId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        if (i != 0) {
            LIZ++;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("an", resourceId);
        eventJsonBuilderNewBuilder.addValuePair("cid", cycleId);
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i));
        TerminalMonitor.monitorStatusRate("monitor_lynx_real_open", i, eventJsonBuilderNewBuilder.build());
    }

    public static void LIZ(int i, String resourceId, String cycleId, String str) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        if (i != 0) {
            LIZ++;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("an", resourceId);
        eventJsonBuilderNewBuilder.addValuePair("cid", cycleId);
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("error_msg", str);
        TerminalMonitor.monitorStatusRate("monitor_f2_prerender", i, eventJsonBuilderNewBuilder.build());
    }

    public static void LIZJ(int i, int i2, String resourceId, String cycleId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        int i3 = LIZ;
        if (i2 == 0) {
            LIZ = 0;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("type", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("an", resourceId);
        eventJsonBuilderNewBuilder.addValuePair("cid", cycleId);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("retry_times", Integer.valueOf(i3));
        TerminalMonitor.monitorStatusRate("monitor_f2_status", i2, eventJsonBuilderNewBuilder.build());
    }
}
