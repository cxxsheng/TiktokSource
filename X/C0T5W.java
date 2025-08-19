package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0T5W, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5W {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String serviceName, String message) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(message, "message");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("message", message);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate(serviceName, i, jSONObjectBuild);
    }
}
