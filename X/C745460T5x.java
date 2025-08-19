package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0T5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745460T5x {
    public static String LIZ(String key, HashMap mobParam) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        String strOptString = null;
        try {
            String str = (String) mobParam.get(key);
            if (str == null) {
                Object obj = mobParam.get("life_extra_info");
                if (!StringExtKt.isNotNullOrEmpty((String) obj)) {
                    obj = null;
                }
                String str2 = (String) obj;
                if (str2 == null) {
                    return null;
                }
                strOptString = new JSONObject(str2).optString(key);
                return strOptString;
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.ut.gro17", "gmvaf", "java/lang/Exception", ProfileManager.VERSION);
            return strOptString;
        }
    }

    public static String LIZIZ(String key, JSONObject mobParam) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        String strOptString = null;
        try {
            String strOptString2 = mobParam.optString(key);
            if (!StringExtKt.isNotNullOrEmpty(strOptString2)) {
                strOptString2 = null;
            }
            if (strOptString2 == null) {
                String strOptString3 = mobParam.optString("life_extra_info");
                if (!StringExtKt.isNotNullOrEmpty(strOptString3)) {
                    strOptString3 = null;
                }
                if (strOptString3 == null) {
                    return null;
                }
                strOptString = new JSONObject(strOptString3).optString(key);
                return strOptString;
            }
            return strOptString2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.ut.gro17", "gmvaf", "java/lang/Exception", ProfileManager.VERSION);
            return strOptString;
        }
    }
}
