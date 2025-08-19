package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20663315me {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String monitorName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ(monitorName);
        if (c20665115mwLIZIZ != null) {
            c20665115mwLIZIZ.LIZJ("duration");
            c20665115mwLIZIZ.LIZLLL();
        }
        C20663715mi.LIZ.remove(monitorName);
    }

    public static void LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitor_");
        sb.append(System.currentTimeMillis());
        String monitorName = StringBuilderCache.release(sb);
        bundle.putString("share_monitor_name", monitorName);
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        C20663715mi.LIZ(monitorName, "ecom_share_open_share_panel_duration");
        LIZIZ(monitorName, "duration");
        LIZIZ(monitorName, "before_share_api_duration");
    }

    public static void LIZIZ(String monitorName, String metricName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ(monitorName);
        if (c20665115mwLIZIZ != null) {
            c20665115mwLIZIZ.LIZIZ(metricName);
        }
    }

    public static void LIZJ(Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String str = "";
        String string = bundle.getString("share_monitor_name", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = bundle.getString("share_id", "");
        string2.toString();
        Map<String, String> logMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_from_cache", String.valueOf(z)), TuplesKt.to("request_page", String.valueOf(bundle.getInt("request_page", 1))), TuplesKt.to("share_id", string2), TuplesKt.to("share_content", bundle.getString("share_content", "")), TuplesKt.to(Scene.SCENE_SERVICE, bundle.getString(Scene.SCENE_SERVICE, "")));
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C20665115mw c20665115mwLIZIZ = C20663715mi.LIZIZ(string);
        if (c20665115mwLIZIZ != null) {
            c20665115mwLIZIZ.LIZ(logMap);
        }
        String string3 = bundle.getString("share_monitor_name");
        if (string3 != null) {
            str = string3;
        }
        C20665115mw c20665115mwLIZIZ2 = C20663715mi.LIZIZ(str);
        if (c20665115mwLIZIZ2 != null) {
            c20665115mwLIZIZ2.LIZJ("before_share_api_duration");
        }
    }
}
