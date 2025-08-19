package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0280, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0280 {
    public static String LIZJ(String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter(str2, str3);
        return builderBuildUpon.build().toString();
    }

    public static String LIZ(String str, String str2, String str3) {
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter != null) {
                return LIZLLL(uri, "url", LIZLLL(Uri.parse(queryParameter), str2, str3).toString()).toString();
            }
            return LIZLLL(uri, str2, str3).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.ou.bu.ut.sku1", "aporreppartordsc", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return str;
        }
    }

    public static String LIZIZ(String str, String str2, Map<String, String> map) {
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter == null || queryParameter.isEmpty()) {
                queryParameter = "{}";
            }
            JSONObject jSONObject = new JSONObject(queryParameter);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return LIZLLL(uri, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.ou.bu.ut.sku1", "aporrepscjp", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return str;
        }
    }

    public static Uri LIZLLL(Uri uri, String str, String str2) {
        if (str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (TextUtils.isEmpty(uri.getQueryParameter(str))) {
                builderBuildUpon.appendQueryParameter(str, str2);
            } else {
                builderBuildUpon.clearQuery();
                for (String str3 : uri.getQueryParameterNames()) {
                    if (!str3.equals(str)) {
                        Iterator<String> it = uri.getQueryParameters(str3).iterator();
                        while (it.hasNext()) {
                            builderBuildUpon.appendQueryParameter(str3, it.next());
                        }
                    } else {
                        builderBuildUpon.appendQueryParameter(str3, str2);
                    }
                }
            }
            return builderBuildUpon.build();
        }
        return uri;
    }
}
