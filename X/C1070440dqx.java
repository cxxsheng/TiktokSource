package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0dqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070440dqx {
    public static void LIZ(String str, String str2, Map map, boolean z, boolean z2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("url", str);
        eventJsonBuilderNewBuilder.addValuePair("errorDesc", str2);
        eventJsonBuilderNewBuilder.addValuePair("fromNotification", Boolean.valueOf(z2));
        HashMap<String, Object> hasMap = eventJsonBuilderNewBuilder.getHasMap();
        if (map != null) {
            hasMap.putAll(map);
        }
        if (z) {
            TerminalMonitor.monitorStatusRate("aweme_open_schema_rate", 0, eventJsonBuilderNewBuilder.build());
        } else {
            TerminalMonitor.monitorStatusRate("aweme_open_schema_rate", 1, eventJsonBuilderNewBuilder.build());
        }
    }
}
