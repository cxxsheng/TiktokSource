package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0H8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440260H8b {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>(3);

    public static Map LIZJ(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                map.put(next, objOpt);
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.Object> LIZ(java.lang.Object r7) {
        /*
            r6 = this;
            java.util.HashMap r5 = new java.util.HashMap
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r6.LIZ
            r5.<init>(r0)
            boolean r0 = r7 instanceof java.util.Map
            java.lang.String r3 = "label_usage"
            r2 = 0
            if (r0 == 0) goto L1c
            r1 = r7
            java.util.Map r1 = (java.util.Map) r1
            boolean r0 = r1.containsKey(r3)
            if (r0 == 0) goto L1c
            java.lang.Object r1 = r1.get(r3)
            goto L2e
        L1c:
            boolean r0 = r7 instanceof org.json.JSONObject
            if (r0 == 0) goto L2d
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            boolean r0 = r7.has(r3)
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r7.opt(r3)
            goto L2e
        L2d:
            r1 = r2
        L2e:
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L39
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L4e
            java.util.Map r2 = LIZJ(r1)     // Catch: java.lang.Exception -> L4e
            goto L48
        L39:
            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L41
            r2 = r1
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> L4e
            goto L48
        L41:
            java.lang.String r1 = "LabelUsage"
            java.lang.String r0 = "invalid parameter type"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r1, r0)     // Catch: java.lang.Exception -> L4e
        L48:
            if (r2 == 0) goto L5d
            r5.putAll(r2)     // Catch: java.lang.Exception -> L4e
            return r5
        L4e:
            r4 = move-exception
            java.lang.String r3 = "c.s.tt.por.lab2"
            java.lang.String r2 = "g"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L5d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440260H8b.LIZ(java.lang.Object):java.util.HashMap");
    }

    public final HashMap<String, Object> LIZIZ(Map<String, Object> map) {
        Map<? extends String, ? extends Object> mapLIZJ;
        HashMap<String, Object> map2 = new HashMap<>(this.LIZ);
        if (map.containsKey("label_usage")) {
            try {
                Object obj = map.get("label_usage");
                if (obj instanceof JSONObject) {
                    mapLIZJ = LIZJ((JSONObject) obj);
                } else if (obj instanceof Map) {
                    mapLIZJ = (Map) obj;
                } else {
                    TTVideoEngineLog.e("LabelUsage", "invalid parameter type");
                    mapLIZJ = null;
                }
                if (mapLIZJ != null) {
                    map2.putAll(mapLIZJ);
                    return map2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.por.lab2", "g", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return map2;
    }
}
