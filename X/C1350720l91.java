package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;

/* renamed from: X.0l91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350720l91 {
    public static void LIZIZ(int i, String str, String str2, boolean z) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("schema_type", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("reflow_type", str);
        eventJsonBuilderNewBuilder.addValuePair("reflow_time", str2);
        eventJsonBuilderNewBuilder.addValuePair("hide_pop", Boolean.valueOf(z));
        eventJsonBuilderNewBuilder.addValuePair("report_status", Boolean.TRUE);
        TerminalMonitor.monitorStatusRate("aweme_reflow_open_success_rate", 0, eventJsonBuilderNewBuilder.build());
    }

    public static void LIZ(int i, String str, String str2, String str3, String str4) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("reflow_errCode", str);
        eventJsonBuilderNewBuilder.addValuePair("reflow_type", str2);
        eventJsonBuilderNewBuilder.addValuePair("reflow_time", str3);
        eventJsonBuilderNewBuilder.addValuePair("report_status", Boolean.TRUE);
        if (!TextUtils.isEmpty(str4)) {
            eventJsonBuilderNewBuilder.addValuePair("reflow_logId", str4);
        }
        TerminalMonitor.monitorStatusRate("aweme_reflow_open_success_rate", i + 1000, eventJsonBuilderNewBuilder.build());
    }
}
