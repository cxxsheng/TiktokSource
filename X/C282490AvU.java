package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0AvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282490AvU {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String logExtra, String uniqueKey) throws JSONException {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2340481Gcl.LIZ.getClass();
        JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
        if (jSONObjectLIZIZ != null) {
            String strOptString = jSONObjectLIZIZ.optString("log_extra");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    JSONObject jSONObject = new JSONObject(logExtra);
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "logExtraJson.keys()");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!jSONObject2.has(next)) {
                            jSONObject2.put(next, jSONObject.get(next));
                        }
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "{\n                    va…tring()\n                }");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.log61", "merlextroi", "java/lang/Exception", ProfileManager.VERSION);
                    return logExtra;
                }
            }
        }
        return logExtra;
    }
}
