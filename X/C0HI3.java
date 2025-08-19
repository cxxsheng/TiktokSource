package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.net.URL;
import java.util.Map;

/* renamed from: X.0HI3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI3 {
    public static void LIZ(Context context, String str, Map<String, String> map) {
        boolean z;
        try {
            URL url = new URL(str);
            int i = 0;
            if (!TextUtils.isEmpty(url.getPath()) && url.getPath().contains("vc/setting")) {
                z = !KevaSpAopHook.getSharedPreferences(context, "bd_turning_settings_init", 0).getBoolean("inited", false);
            } else {
                z = true;
            }
            StringBuilder sb = new StringBuilder("n=");
            if (z) {
                i = 1;
            }
            sb.append(i);
            sb.append(";");
            map.put("x-tt-request-tag", sb.toString() + "t=0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.TrafficColorHelper", "addColorToHeader", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
