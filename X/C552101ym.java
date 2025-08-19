package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C552101ym {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Map mapLIZIZ = null;
        if (z) {
            return null;
        }
        try {
            mapLIZIZ = LIZIZ(new JSONObject(str));
            return mapLIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ProfileTagMobUtil", "getExtraMobParamsMap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            PandaLog.LIZIZ("ProfileTagMobUtil", "getExtraMobParamsMap error: " + e);
            return mapLIZIZ;
        }
    }

    public static Map LIZIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optLong(next)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optDouble(next)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optInt(next)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                String strOptString = jSONObject.optString(next);
                strOptString.toString();
                linkedHashMap.put(next, strOptString);
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optBoolean(next)));
            } else {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, "");
            }
        }
        return linkedHashMap;
    }
}
