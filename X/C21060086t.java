package X;

import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.086t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21060086t {
    @JvmStatic
    public static JSONObject LIZ(int i, String str, String str2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (i != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, str2);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }

    @JvmStatic
    public static void LIZIZ(int i, int i2, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        TerminalMonitor.monitorStatusRate("monitor_bind_phone", i, LIZ(i2, str, scene));
    }
}
