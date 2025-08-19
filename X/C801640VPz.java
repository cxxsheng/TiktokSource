package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801640VPz {
    @JvmStatic
    public static JSONObject LIZ(Integer num, String str, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (num == null || num.intValue() != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", num);
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        if (!TextUtils.isEmpty(scene)) {
            eventJsonBuilderNewBuilder.addValuePair("extra_scene", scene);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }

    @JvmStatic
    public static void LIZIZ(int i, long j, Integer num, String str, String str2) throws JSONException {
        JSONObject jSONObjectLIZ = LIZ(num, str, "");
        jSONObjectLIZ.put("target_app_id", j);
        jSONObjectLIZ.put("enter_from", str2);
        TerminalMonitor.monitorStatusRate("monitor_switch_account", i, jSONObjectLIZ);
    }
}
