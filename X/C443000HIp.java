package X;

import O.O;
import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443000HIp {
    public static Map LIZ() {
        String strC;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Context contextLIZIZ = C463110Hz8.LIZIZ();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) contextLIZIZ.getSystemService("window");
        if (windowManager != null) {
            try {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.us.eng1.w.ut.SettingsParamUtils", "getScreenDpi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        linkedHashMap.put("widget_dpi", String.valueOf(displayMetrics.densityDpi));
        if (C0H91.LIZIZ()) {
            strC = C0H91.LIZIZ;
        } else {
            strC = C0HI4.LIZJ;
            if (C0HI4.LJIIIIZZ()) {
                try {
                    JSONObject jSONObject = new JSONObject(C0HI4.LIZ());
                    new StringBuilder();
                    strC = O.C(strC, "-harmony_version:", jSONObject.optString("version"));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.pus.ut.WidgetRomUtils", "getRomForWidget", "org/json/JSONException", ProfileManager.VERSION);
                    throw new RuntimeException(e2);
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(strC, "getRomForWidget()");
        linkedHashMap.put("widget_rom", strC);
        WindowManager windowManager2 = (WindowManager) C463110Hz8.LIZIZ().getSystemService("window");
        Point point = new Point();
        windowManager2.getDefaultDisplay().getRealSize(point);
        linkedHashMap.put("widget_window_w", String.valueOf(point.x));
        linkedHashMap.put("widget_window_h", String.valueOf(point.y));
        Context contextLIZIZ2 = C463110Hz8.LIZIZ();
        linkedHashMap.put("widget_window_w_dp", String.valueOf((int) ((point.x / contextLIZIZ2.getResources().getDisplayMetrics().density) + 0.5f)));
        Context contextLIZIZ3 = C463110Hz8.LIZIZ();
        linkedHashMap.put("widget_window_h_dp", String.valueOf((int) ((point.y / contextLIZIZ3.getResources().getDisplayMetrics().density) + 0.5f)));
        return linkedHashMap;
    }
}
