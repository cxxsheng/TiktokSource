package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19548811Tn {
    public static Map<String, String> LIZ;
    public static Map<String, String> LIZIZ;

    public static Map LIZ() {
        Map<String, String> map = LIZIZ;
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    public static boolean LIZJ() {
        HostProxy.getHostService().getLogService().LLFFF();
        if (Intrinsics.areEqual("livesdk_", "gpsdk_")) {
            return true;
        }
        return false;
    }

    public static Map LIZIZ(String str) {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z2 = false;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z2 = true;
        }
        if (z2) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, (String) jSONObject.opt(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.thi4", "gthilp", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("", String.valueOf(e.getMessage()));
            }
        }
        return linkedHashMap;
    }
}
