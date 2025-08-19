package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442920HIh {
    public static boolean LIZIZ(String str) {
        if (!str.startsWith("/system/lib") && !str.startsWith("/vendor/lib") && !str.startsWith("/apex/")) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append((CharSequence) str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.BuildId", "buildIDToUUID", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return sb.toString().toUpperCase();
    }

    public static void LIZLLL(Map map, JSONObject jSONObject) throws JSONException {
        String strSubstring;
        int iLastIndexOf;
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            try {
                String str = (String) entry.getKey();
                if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(47)) != -1) {
                    strSubstring = str.substring(iLastIndexOf + 1);
                    int iIndexOf = strSubstring.indexOf(".apk!");
                    if (iIndexOf != -1) {
                        strSubstring = strSubstring.substring(iIndexOf + 5);
                    }
                } else {
                    strSubstring = null;
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    JSONObject jSONObject2 = new JSONObject();
                    C1265410ivQ.LJIIIZ(jSONObject2, "lib_name", strSubstring);
                    C1265410ivQ.LJIIIZ(jSONObject2, "lib_uuid", LIZ((String) entry.getValue()));
                    jSONArray.put(jSONObject2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.BuildId", "putToJson", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C1265410ivQ.LJIIIZ(jSONObject, "crash_lib_uuid", jSONArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.io.File r8, org.json.JSONObject r9, boolean r10) {
        /*
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r10 == 0) goto L98
            java.io.File r2 = new java.io.File
            java.lang.String r0 = "tombstone.txt"
            r2.<init>(r8, r0)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L89
            java.lang.String r0 = "^ {4}(/(?:[^/]+/)+[^.]+\\.so) \\(BuildId: ([0-9a-f]+)\\).*"
            java.util.regex.Pattern r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L77
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L77
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L77
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L77
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L77
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L77
        L2f:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L86
            java.lang.String r0 = "build id:"
            boolean r0 = r1.startsWith(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L2f
        L3d:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L2f
            java.lang.String r0 = "    /"
            boolean r0 = r1.startsWith(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L2f
            java.util.regex.Matcher r3 = r5.matcher(r1)     // Catch: java.lang.Throwable -> L7a
            boolean r0 = r3.find()     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L3d
            int r0 = r3.groupCount()     // Catch: java.lang.Throwable -> L7a
            r1 = 2
            if (r0 != r1) goto L3d
            r0 = 1
            java.lang.String r2 = r3.group(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = r3.group(r1)     // Catch: java.lang.Throwable -> L7a
            if (r2 == 0) goto L3d
            boolean r0 = LIZIZ(r2)     // Catch: java.lang.Throwable -> L7a
            if (r0 != 0) goto L3d
            boolean r0 = r7.containsKey(r2)     // Catch: java.lang.Throwable -> L7a
            if (r0 != 0) goto L3d
            r7.put(r2, r1)     // Catch: java.lang.Throwable -> L7a
            goto L3d
        L77:
            r5 = move-exception
            r4 = 0
            goto L7b
        L7a:
            r5 = move-exception
        L7b:
            java.lang.String r3 = "c.b.cr.dumper.BuildId"
            java.lang.String r2 = "loadBuildIdFromTombstone"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
        L86:
            X.C1265480ivX.LIZ(r4)
        L89:
            X.0HIe r2 = new X.0HIe
            java.io.File r1 = new java.io.File
            java.lang.String r0 = "nstack.txt"
            r1.<init>(r8, r0)
            r2.<init>(r1)
            r2.LIZJ(r6)
        L98:
            X.0HIf r2 = new X.0HIf
            java.io.File r1 = new java.io.File
            java.lang.String r0 = "rountines.txt"
            r1.<init>(r8, r0)
            r2.<init>(r1)
            r2.LIZJ(r6)
            java.util.Iterator r2 = r6.iterator()
        Lac:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = LIZIZ(r1)
            if (r0 != 0) goto Lac
            boolean r0 = r7.containsKey(r1)
            if (r0 != 0) goto Lac
            java.lang.String r0 = com.bytedance.crash.jni.NativeBridge.LIZ(r1)
            if (r0 == 0) goto Lac
            r7.put(r1, r0)
            goto Lac
        Lce:
            LIZLLL(r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C442920HIh.LIZJ(java.io.File, org.json.JSONObject, boolean):void");
    }
}
