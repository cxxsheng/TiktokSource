package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mira.Mira;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459590HtS implements InterfaceC1266860ixl {
    public final JSONArray LIZ() {
        boolean z;
        JSONArray jSONArray = new JSONArray();
        for (Plugin plugin : Mira.LIZJ()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_installed", plugin.LJIILL());
                if (plugin.n < 3) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObject.put("is_installing", z);
                jSONObject.put("version_code", plugin.c);
                jSONObject.put(Constants.PACKAGE_NAME, plugin.a);
                jSONObject.put("release_build", plugin.b);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.mir.NpthMira$1", "gplui", "java/lang/Throwable", ProfileManager.VERSION);
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}
