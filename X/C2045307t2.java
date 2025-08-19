package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2045307t2 {
    public static final JSONObject LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            eventJsonBuilderNewBuilder.addValuePair(entry.getKey(), entry.getValue());
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }
}
