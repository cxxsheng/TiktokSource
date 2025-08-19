package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VHR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHR {
    public static void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C793990UyY.LIZ = str;
    }

    @JvmStatic
    public static JSONObject LIZ(String str, String str2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("type", str);
        if (!TextUtils.isEmpty(str2)) {
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str2);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }

    @JvmStatic
    public static void LIZJ(Integer num, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("url_path", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", num);
        TerminalMonitor.monitorStatusRate("two_step_auth", 0, eventJsonBuilderNewBuilder.build());
    }

    @JvmStatic
    public static void LIZLLL(int i, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        TerminalMonitor.monitorStatusRate("two_step_network_intercepted", 1, eventJsonBuilderNewBuilder.build());
    }

    @JvmStatic
    public static void LIZIZ(int i, String str, String str2, String str3) {
        int i2;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            eventJsonBuilderNewBuilder.addValuePair("enter_method", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            eventJsonBuilderNewBuilder.addValuePair("theme_id", str3);
        }
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        TerminalMonitor.monitorStatusRate("monitor_login_verified_env", i2, eventJsonBuilderNewBuilder.build());
    }
}
