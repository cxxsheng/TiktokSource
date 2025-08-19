package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0j4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270920j4J {
    public final Context LIZ;
    public final Intent LIZIZ;

    public static Map LIZLLL(Uri uri) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : uri.getQuery().split("&")) {
            int iIndexOf = str.indexOf("=");
            linkedHashMap.put(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.net.Uri r9) {
        /*
            r8 = this;
            java.lang.String r3 = "log_extra"
            java.lang.String r7 = "cid"
            java.lang.String r2 = "ad_data_params"
            java.lang.String r5 = "union_user_id"
            if (r9 == 0) goto Lab
            java.lang.String r0 = r9.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lab
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "source=ad_search"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lab
            java.util.Map r6 = LIZLLL(r9)     // Catch: java.lang.Exception -> L9f
            boolean r0 = r6.containsKey(r2)     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = ""
            if (r0 == 0) goto L70
            r0 = r6
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Exception -> L9f
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Exception -> L9f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L9f
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L9f
            if (r0 != 0) goto L70
            X.089r r0 = new X.089r     // Catch: java.lang.Exception -> L9f
            r0.<init>()     // Catch: java.lang.Exception -> L9f
            java.lang.reflect.Type r1 = r0.getType()     // Catch: java.lang.Exception -> L9f
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.Exception -> L9f
            com.google.gson.Gson r0 = r0.getGson()     // Catch: java.lang.Exception -> L9f
            java.lang.Object r2 = r0.fromJson(r2, r1)     // Catch: java.lang.Exception -> L9f
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> L9f
            boolean r0 = r2.containsKey(r7)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r2.get(r7)     // Catch: java.lang.Exception -> L9f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L9f
        L5e:
            boolean r0 = r2.containsKey(r3)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L6d
            java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L9f
            goto L6d
        L6b:
            r1 = r4
            goto L5e
        L6d:
            r3 = r4
            r4 = r1
            goto L71
        L70:
            r3 = r4
        L71:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9f
            r2.<init>()     // Catch: java.lang.Exception -> L9f
            boolean r0 = r6.containsKey(r5)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L85
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6     // Catch: java.lang.Exception -> L9f
            java.lang.Object r0 = r6.get(r5)     // Catch: java.lang.Exception -> L9f
            r2.put(r5, r0)     // Catch: java.lang.Exception -> L9f
        L85:
            X.12Wh r1 = X.C19810912Wi.LIZ()     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = "splash_ad_search"
            r1.LIZ = r0     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = "launch_log_search"
            r1.LIZIZ = r0     // Catch: java.lang.Exception -> L9f
            r1.LIZJ = r4     // Catch: java.lang.Exception -> L9f
            r1.LJIIIIZZ(r3)     // Catch: java.lang.Exception -> L9f
            r1.LJI(r2)     // Catch: java.lang.Exception -> L9f
            android.content.Context r0 = r8.LIZ     // Catch: java.lang.Exception -> L9f
            r1.LJIIJ(r0)     // Catch: java.lang.Exception -> L9f
            return
        L9f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ap.tea.lau3.dee8"
            java.lang.String r2 = "senadseal"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1270920j4J.LIZIZ(android.net.Uri):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.net.Uri r9) {
        /*
            r8 = this;
            java.lang.String r3 = "log_extra"
            java.lang.String r7 = "cid"
            java.lang.String r2 = "ad_data_params"
            java.lang.String r5 = "union_user_id"
            if (r9 == 0) goto Lab
            java.lang.String r0 = r9.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lab
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "source=ad_union"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lab
            java.util.Map r6 = LIZLLL(r9)     // Catch: java.lang.Exception -> L9f
            boolean r0 = r6.containsKey(r2)     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = ""
            if (r0 == 0) goto L70
            r0 = r6
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Exception -> L9f
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Exception -> L9f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L9f
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L9f
            if (r0 != 0) goto L70
            X.089q r0 = new X.089q     // Catch: java.lang.Exception -> L9f
            r0.<init>()     // Catch: java.lang.Exception -> L9f
            java.lang.reflect.Type r1 = r0.getType()     // Catch: java.lang.Exception -> L9f
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.Exception -> L9f
            com.google.gson.Gson r0 = r0.getGson()     // Catch: java.lang.Exception -> L9f
            java.lang.Object r2 = r0.fromJson(r2, r1)     // Catch: java.lang.Exception -> L9f
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> L9f
            boolean r0 = r2.containsKey(r7)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r2.get(r7)     // Catch: java.lang.Exception -> L9f
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L9f
        L5e:
            boolean r0 = r2.containsKey(r3)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L6d
            java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Exception -> L9f
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L9f
            goto L6d
        L6b:
            r1 = r4
            goto L5e
        L6d:
            r3 = r4
            r4 = r1
            goto L71
        L70:
            r3 = r4
        L71:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9f
            r2.<init>()     // Catch: java.lang.Exception -> L9f
            boolean r0 = r6.containsKey(r5)     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto L85
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6     // Catch: java.lang.Exception -> L9f
            java.lang.Object r0 = r6.get(r5)     // Catch: java.lang.Exception -> L9f
            r2.put(r5, r0)     // Catch: java.lang.Exception -> L9f
        L85:
            X.12Wh r1 = X.C19810912Wi.LIZ()     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = "splash_ad_union"
            r1.LIZ = r0     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = "launch_log_union"
            r1.LIZIZ = r0     // Catch: java.lang.Exception -> L9f
            r1.LIZJ = r4     // Catch: java.lang.Exception -> L9f
            r1.LJIIIIZZ(r3)     // Catch: java.lang.Exception -> L9f
            r1.LJI(r2)     // Catch: java.lang.Exception -> L9f
            android.content.Context r0 = r8.LIZ     // Catch: java.lang.Exception -> L9f
            r1.LJIIJ(r0)     // Catch: java.lang.Exception -> L9f
            return
        L9f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ap.tea.lau3.dee8"
            java.lang.String r2 = "senadunil"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1270920j4J.LIZJ(android.net.Uri):void");
    }

    public C1270920j4J(Context context, Intent intent) {
        this.LIZ = context;
        this.LIZIZ = intent;
    }

    public static void LIZ(Uri.Builder builder, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            builder.appendQueryParameter(str, str2);
        }
    }
}
