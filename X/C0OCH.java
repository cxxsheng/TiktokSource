package X;

import android.net.Uri;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OCH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OCH {
    public static JSONObject LIZ = new JSONObject();
    public static JSONObject LIZIZ = new JSONObject();
    public static Uri LIZJ = Uri.EMPTY;
    public static final Map<String, C0OCJ> LIZLLL = new LinkedHashMap();
    public static final Map<String, Object> LJ = new LinkedHashMap();
    public static final Map<String, C0OCJ> LJFF = new LinkedHashMap();
    public static final Map<String, Object> LJI = new LinkedHashMap();
    public static final Map<String, C0OCJ> LJII = new LinkedHashMap();
    public static final Map<String, Object> LJIIIIZZ = new LinkedHashMap();
    public static final Map<String, C0OCK> LJIIIZ = new LinkedHashMap();
    public static final Map<String, ECBaseBridgeMethod.IReturn> LJIIJ = new LinkedHashMap();

    public static void LIZ() {
        ((LinkedHashMap) LJ).clear();
        ((LinkedHashMap) LIZLLL).clear();
        ((LinkedHashMap) LJI).clear();
        ((LinkedHashMap) LJFF).clear();
        ((LinkedHashMap) LJIIIIZZ).clear();
        ((LinkedHashMap) LJII).clear();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b A[ADDED_TO_REGION, REMOVE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZJ(X.C0OCJ r6) {
        /*
            java.lang.String r1 = r6.LIZIZ
            int r0 = r1.hashCode()
            r3 = 1
            r5 = 0
            switch(r0) {
                case -1613114217: goto L56;
                case -907987551: goto L41;
                case 94844771: goto L36;
                case 794212742: goto L18;
                default: goto Lb;
            }
        Lb:
            java.lang.String r2 = r6.LIZLLL
        Ld:
            java.lang.String r1 = r6.LIZ
            java.lang.String r0 = "number"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8a
            goto L74
        L18:
            java.lang.String r0 = "cj_info"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lb
            org.json.JSONObject r1 = X.C0OCH.LIZ
            java.lang.String r0 = r6.LIZJ
            java.lang.String r2 = r1.optString(r0)
            if (r2 == 0) goto L31
            int r0 = r2.length()
            if (r0 == 0) goto L31
            r3 = 0
        L31:
            if (r3 == 0) goto Ld
            java.lang.String r2 = r6.LIZLLL
            goto Ld
        L36:
            java.lang.String r0 = "const"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = r6.LIZLLL
            goto Ld
        L41:
            java.lang.String r0 = "schema"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lb
            android.net.Uri r1 = X.C0OCH.LIZJ
            java.lang.String r0 = r6.LIZJ
            java.lang.String r2 = r1.getQueryParameter(r0)
            if (r2 != 0) goto Ld
            java.lang.String r2 = r6.LIZLLL
            goto Ld
        L56:
            java.lang.String r0 = "entrance_info"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lb
            org.json.JSONObject r1 = X.C0OCH.LIZIZ
            java.lang.String r0 = r6.LIZJ
            java.lang.String r2 = r1.optString(r0)
            if (r2 == 0) goto L6f
            int r0 = r2.length()
            if (r0 == 0) goto L6f
            r3 = 0
        L6f:
            if (r3 == 0) goto Ld
            java.lang.String r2 = r6.LIZLLL
            goto Ld
        L74:
            int r5 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L79
            goto L85
        L79:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.co.hy.ut.ord3"
            java.lang.String r2 = "gva"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L85:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            goto L9c
        L8a:
            java.lang.String r0 = "boolean"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La0
            java.lang.String r0 = "true"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L9c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        La0:
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L9c
            java.lang.Object r2 = org.json.JSONObject.NULL
            goto L9c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OCH.LIZJ(X.0OCJ):java.lang.Object");
    }

    public static void LIZIZ(int i, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("status", i);
        iReturn.onRawSuccess(jSONObject);
    }

    public static void LJ(C0OCK c0ock, String str) {
        ECBaseBridgeMethod.IReturn iReturnRemove = LJIIJ.remove(str);
        if (iReturnRemove == null) {
            LJIIIZ.put(str, c0ock);
            return;
        }
        int i = c0ock.LIZIZ;
        if (i == 1) {
            LJFF(c0ock, iReturnRemove);
        } else {
            LIZIZ(i, iReturnRemove);
        }
    }

    public static void LJFF(C0OCK c0ock, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("data", new JSONObject(c0ock.LIZ));
            jSONObject.put("status", c0ock.LIZIZ);
            iReturn.onRawSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ord3", "su", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(3, iReturn);
        }
    }

    public static void LIZLLL(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -42570899) {
                        if (iHashCode != 911923416) {
                            if (iHashCode == 1124837331 && str.equals("ec_order_outside")) {
                                Map<String, C0OCJ> map = LIZLLL;
                                String strOptString = jSONObjectOptJSONObject2.optString("type", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                String strOptString2 = jSONObjectOptJSONObject2.optString("from", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                String strOptString3 = jSONObjectOptJSONObject2.optString("key", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                String strOptString4 = jSONObjectOptJSONObject2.optString("default", "");
                                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                map.put(next, new C0OCJ(strOptString, strOptString2, strOptString3, strOptString4));
                            }
                        } else if (str.equals("ec_order_shop_request")) {
                            Map<String, C0OCJ> map2 = LJFF;
                            String strOptString5 = jSONObjectOptJSONObject2.optString("type", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                            String strOptString6 = jSONObjectOptJSONObject2.optString("from", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                            String strOptString7 = jSONObjectOptJSONObject2.optString("key", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                            String strOptString8 = jSONObjectOptJSONObject2.optString("default", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                            map2.put(next, new C0OCJ(strOptString5, strOptString6, strOptString7, strOptString8));
                        }
                    } else if (str.equals("ec_order_product_request")) {
                        Map<String, C0OCJ> map3 = LJII;
                        String strOptString9 = jSONObjectOptJSONObject2.optString("type", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                        String strOptString10 = jSONObjectOptJSONObject2.optString("from", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                        String strOptString11 = jSONObjectOptJSONObject2.optString("key", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                        String strOptString12 = jSONObjectOptJSONObject2.optString("default", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                        map3.put(next, new C0OCJ(strOptString9, strOptString10, strOptString11, strOptString12));
                    }
                }
            }
        }
    }
}
