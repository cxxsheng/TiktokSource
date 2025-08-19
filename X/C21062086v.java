package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.086v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21062086v {
    @JvmStatic
    public static void LIZ(int i, int i2, int i3, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (i3 != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i3));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        eventJsonBuilderNewBuilder.addValuePair("send_type", Integer.valueOf(i2));
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_send_sms", i, jSONObjectBuild);
    }
}
