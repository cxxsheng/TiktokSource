package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.025A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025A {
    public static List<Pair<String, String>> LIZIZ(JSONObject jSONObject) {
        String string;
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                string = JSONObjectProtectorUtils.getString(jSONObject, next);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.twice_verify.TwiceVerifyUtil", "jsonToPairList", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                string = null;
            }
            arrayList.add(new Pair(next, string));
        }
        return arrayList;
    }

    public static StringBuilder LIZ(String str, JSONObject jSONObject) {
        String string;
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                string = JSONObjectProtectorUtils.getString(jSONObject, next);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.twice_verify.TwiceVerifyUtil", "apcomp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                string = null;
            }
            arrayList.add(new Pair(next, string));
        }
        sb.append(NetworkUtils.format(arrayList, "UTF-8"));
        return sb;
    }
}
