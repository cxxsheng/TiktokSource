package cn.com.chinatelecom.account.api.e;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.CtAuth;
import cn.com.chinatelecom.account.api.d.g;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class a {
    public static final String a = "a";
    public static HashMap<String, String> b = new HashMap<>();

    public static long a(Context context) {
        return c.b(context, "key_difference_time", 0L);
    }

    public static cn.com.chinatelecom.account.api.d.d a(Context context, HttpURLConnection httpURLConnection, boolean z) {
        if (!z) {
            return null;
        }
        cn.com.chinatelecom.account.api.d.d dVar = new cn.com.chinatelecom.account.api.d.d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("p");
            if (list != null && list.size() > 0) {
                String str = list.get(0);
                String str2 = a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request protocol : ");
                sb.append(str);
                CtAuth.info(str2, StringBuilderCache.release(sb));
                dVar.b = false;
            }
            List<String> list2 = headerFields.get("Set-Cookie");
            if (list2 != null && list2.size() > 0) {
                int i = 0;
                while (true) {
                    if (i >= list2.size()) {
                        break;
                    }
                    String str3 = list2.get(0);
                    if (!TextUtils.isEmpty(str3) && str3.contains("gw_auth")) {
                        dVar.a = a(str3, "gw_auth");
                        break;
                    }
                    i++;
                }
            }
            List<String> list3 = headerFields.get("Log-Level");
            if (list3 != null && !list3.isEmpty()) {
                for (int i2 = 0; i2 < list3.size(); i2++) {
                    String str4 = list3.get(0);
                    if (!TextUtils.isEmpty(str4)) {
                        f.a(context, str4);
                    }
                }
            }
            List<String> list4 = headerFields.get("p-reset");
            if (list4 != null && !list4.isEmpty()) {
                String str5 = list4.get(0);
                if (!TextUtils.isEmpty(str5)) {
                    a(context, str5);
                }
            }
            List<String> list5 = headerFields.get("p-ikgx");
            if (list5 != null && !list5.isEmpty()) {
                String str6 = list5.get(0);
                if (!TextUtils.isEmpty(str6)) {
                    dVar.c = str6;
                    g.d = str6;
                    return dVar;
                }
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return dVar;
    }

    public static cn.com.chinatelecom.account.api.d.d a(HttpURLConnection httpURLConnection) {
        cn.com.chinatelecom.account.api.d.d dVar = new cn.com.chinatelecom.account.api.d.d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("rdt_allow");
            if (list != null && list.size() > 0) {
                dVar.d = list.get(0);
                String str = a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request method : ");
                sb.append(dVar.d);
                CtAuth.info(str, StringBuilderCache.release(sb));
            }
            List<String> list2 = headerFields.get("p-ikgx");
            if (list2 != null && !list2.isEmpty()) {
                String str2 = list2.get(0);
                if (!TextUtils.isEmpty(str2)) {
                    dVar.c = str2;
                    return dVar;
                }
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return dVar;
    }

    public static synchronized String a(int i) {
        return i == cn.com.chinatelecom.account.api.a.d ? "presdk" : "preauthIfaa";
    }

    public static String a(String str, String str2) {
        String str3 = "";
        try {
            String[] strArrSplit = str.split(";");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(str2)) {
                    str3 = strArrSplit[i].split("=")[1];
                    return str3;
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return str3;
    }

    public static JSONObject a(Context context, cn.com.chinatelecom.account.api.d.h hVar, String str, Network network, boolean z, String str2) throws JSONException {
        JSONObject jSONObject;
        if (hVar == null || (jSONObject = hVar.b) == null) {
            return j.b();
        }
        try {
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (hVar.a == -1 || TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        int iOptInt = jSONObject.optInt("result");
        String strOptString = jSONObject.optString("data");
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(h.a(strOptString, str));
                if (iOptInt == 0) {
                    jSONObject2.put("gwAuth", hVar.c);
                }
                if (iOptInt == -10020) {
                    jSONObject.put("taskId", str);
                }
                jSONObject.put("data", jSONObject2);
            } catch (Throwable th) {
                CtAuth.warn(a, "dct", th);
                jSONObject.put("data", (Object) null);
            }
        }
        if (iOptInt != 30002 || !z) {
            if (iOptInt == -10009 || iOptInt == -30001) {
                long jOptLong = jSONObject.optLong("timeStamp", -1L);
                if (jOptLong == -1) {
                    b(context);
                    return jSONObject;
                }
                a(context, jOptLong);
                return jSONObject;
            }
            return jSONObject;
        }
        JSONObject jSONObject3 = (JSONObject) jSONObject.opt("data");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("urls");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return a(context, arrayList, str, network, str2);
    }

    public static JSONObject a(Context context, List<String> list, String str, Network network, String str2) {
        for (int i = 0; i < list.size(); i++) {
            try {
                String str3 = list.get(i);
                if (TextUtils.isEmpty(str3)) {
                    continue;
                } else {
                    g.c(context);
                    g.a aVar = new g.a();
                    try {
                        aVar.b(str2);
                        try {
                            aVar.a(network);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        JSONObject jSONObjectA = a(context, new cn.com.chinatelecom.account.api.d.b(context).a(str3, "", 0, aVar.a()), str, network, false, str2);
                        if (jSONObjectA != null && jSONObjectA.optInt("result") == 0) {
                            return jSONObjectA;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cn.com.chinatelecom.account.api.a.d.a(j.b));
        sb.append("- redirect 30002 ");
        return j.a(80001, StringBuilderCache.release(sb));
    }

    public static void a(Context context, long j) {
        if (j > 0) {
            c.a(context, "key_difference_time", j - System.currentTimeMillis());
        }
    }

    public static void a(Context context, String str) {
        c.a(context, "key_p_rset_v3.8.12", str);
    }

    public static void b(Context context) {
        String strA = d.a();
        g.a aVar = new g.a();
        aVar.a("reqTimestamp");
        aVar.b(strA);
        JSONObject jSONObject = new cn.com.chinatelecom.account.api.d.b(context).a(g.b(), "", 1, aVar.a()).b;
        if (jSONObject != null) {
            a(context, jSONObject.optLong("msg", -1L));
        }
    }
}
