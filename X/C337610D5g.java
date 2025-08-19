package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337610D5g {
    public static final HashMap<String, JSONObject> LIZ = new HashMap<>();
    public static final String[] LIZIZ = {"meta_params", "entrance_info", "log_data", "cid", "creative_id", "log_extra", "cj_info"};

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJ(java.lang.String r4) {
        /*
            if (r4 == 0) goto La
            int r0 = r4.length()     // Catch: java.lang.Exception -> L13
            if (r0 <= 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 == 0) goto L24
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L13
            r0.<init>(r4)     // Catch: java.lang.Exception -> L13
            return r0
        L13:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.ut.com109"
            java.lang.String r2 = "tjsonobornu"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "json_format_error"
            com.bytedance.article.common.monitor.stack.ExceptionMonitor.ensureNotReachHere(r0)
        L24:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C337610D5g.LJ(java.lang.String):org.json.JSONObject");
    }

    @JvmStatic
    public static final String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriBuild = Uri.parse(url);
        String queryParameter = uriBuild.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return url;
        }
        Uri uri = Uri.parse(queryParameter);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "url") && TextUtils.isEmpty(uri.getQueryParameter(str))) {
                builderBuildUpon.appendQueryParameter(str, uriBuild.getQueryParameter(str));
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!TextUtils.isEmpty(uriBuild.getQueryParameter("url"))) {
            Uri.Builder builderBuildUpon2 = uriBuild.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon2, "buildUpon(...)");
            builderBuildUpon2.clearQuery();
            for (String str2 : uriBuild.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str2, "url")) {
                    Iterator<String> it = uriBuild.getQueryParameters(str2).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon2.appendQueryParameter(str2, it.next());
                    }
                } else {
                    builderBuildUpon2.appendQueryParameter(str2, string);
                }
            }
            uriBuild = builderBuildUpon2.build();
        }
        return String.valueOf(uriBuild);
    }

    @JvmStatic
    public static final String LIZIZ(String url) throws JSONException {
        JSONObject jSONObjectLJ;
        boolean z;
        String queryParameter;
        JSONObject jSONObjectLJ2;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "rifle_mega_object", false, 2, (Object) null)) {
            JSONObject jSONObject = new JSONObject();
            Uri uri = Uri.parse(url);
            String queryParameter2 = uri.getQueryParameter("rifle_mega_object");
            if (queryParameter2 == null || (jSONObjectLJ = LJ(queryParameter2)) == null) {
                return url;
            }
            String element = jSONObjectLJ.optString("entrance_info");
            String queryParameter3 = uri.getQueryParameter("entrance_info");
            if (queryParameter3 != null) {
                if (queryParameter3.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    queryParameter3 = null;
                }
                if (queryParameter3 != null) {
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    element = LIZJ(element, queryParameter3);
                }
            }
            String element2 = jSONObjectLJ.optString("log_data");
            String queryParameter4 = uri.getQueryParameter("log_data");
            if (queryParameter4 != null) {
                if (queryParameter4.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    queryParameter4 = null;
                }
                if (queryParameter4 != null) {
                    Intrinsics.checkNotNullExpressionValue(element2, "element");
                    element2 = LIZJ(element2, queryParameter4);
                }
            }
            String strOptString = jSONObjectLJ.optString("log_extra");
            String strOptString2 = jSONObjectLJ.optString("cid");
            String strOptString3 = jSONObjectLJ.optString("ad_extra_data");
            String strOptString4 = jSONObjectLJ.optString("cj_info");
            if (strOptString4 != null && strOptString4.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z || (queryParameter = uri.getQueryParameter("cj_info")) == null) {
                queryParameter = strOptString4;
            }
            String strOptString5 = jSONObjectLJ.optString("creative_id");
            LIZLLL("entrance_info", element, jSONObject);
            LIZLLL("log_data", element2, jSONObject);
            LIZLLL("log_extra", strOptString, jSONObject);
            LIZLLL("cid", strOptString2, jSONObject);
            LIZLLL("ad_extra_data", strOptString3, jSONObject);
            LIZLLL("cj_info", queryParameter, jSONObject);
            LIZLLL("creative_id", strOptString5, jSONObject);
            String strOptString6 = jSONObjectLJ.optString("adinfojson");
            if (strOptString6 != null && (jSONObjectLJ2 = LJ(strOptString6)) != null) {
                Iterator<String> itKeys = jSONObjectLJ2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObjectLJ2.opt(next));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.ut.com109", "chhmegdwur", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            Intrinsics.checkNotNull(uri);
            String[] strArr = LIZIZ;
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str : queryParameterNames) {
                if (!Intrinsics.areEqual(str, "rifle_mega_object") && !ArraysKt___ArraysKt.contains(strArr, str)) {
                    builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
                }
            }
            Uri uriBuild = builderClearQuery.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            builderBuildUpon.appendQueryParameter("rifle_mega_object_id", string);
            LIZ.put(string, jSONObject);
            String string2 = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            try {
                string2 = LIZ(string2);
            } catch (UnsupportedOperationException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.ut.com109", "chhmegdwur", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("url", string2);
            jSONObject2.put("rifle_mega_object_id", string);
            ApmAgent.monitorEvent("ec_rifle_mega_object", jSONObject2, null, null);
            return string2;
        }
        JSONObject jSONObject3 = new JSONObject();
        Uri uri2 = Uri.parse(url);
        for (String str2 : LIZIZ) {
            String queryParameter5 = uri2.getQueryParameter(str2);
            if (queryParameter5 != null) {
                jSONObject3.put(str2, queryParameter5);
            }
        }
        Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
        Uri.Builder builderClearQuery2 = uri2.buildUpon().clearQuery();
        for (String str3 : queryParameterNames2) {
            if (!ArraysKt___ArraysKt.contains(LIZIZ, str3)) {
                builderClearQuery2.appendQueryParameter(str3, uri2.getQueryParameter(str3));
            }
        }
        builderClearQuery2.appendQueryParameter("rifle_mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        String string3 = builderClearQuery2.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return LIZIZ(string3);
    }

    public static String LIZJ(String str, String str2) throws JSONException {
        JSONObject jSONObjectLJ = LJ(str2);
        if (jSONObjectLJ != null) {
            JSONObject jSONObjectLJ2 = LJ(str);
            if (jSONObjectLJ2 != null) {
                Iterator<String> itKeys = jSONObjectLJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObjectLJ2.has(next)) {
                        jSONObjectLJ2.put(next, jSONObjectLJ.get(next));
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        }
        return str;
    }

    public static void LIZLLL(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str2 != null && str2.length() != 0) {
            jSONObject.put(str, str2);
        }
    }
}
