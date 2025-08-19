package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.MiniGameCloudSettings;
import kotlin.Lazy;
import org.json.JSONObject;

/* renamed from: X.0InA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481170InA {
    public static boolean LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameCloudSettings.config: ");
        Lazy<JSONObject> lazy = MiniGameCloudSettings.LIZ;
        sb.append(lazy.getValue());
        BdpLogger.d("MiniGameCloudSettings", StringBuilderCache.release(sb));
        JSONObject value = lazy.getValue();
        if (value != null && value.optBoolean("totalSwitch")) {
            if (str == null) {
                str = "";
            }
            if (LIZ(str).LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064 A[Catch: Exception -> 0x0071, TryCatch #0 {Exception -> 0x0071, blocks: (B:8:0x0020, B:10:0x0026, B:12:0x0038, B:14:0x0044, B:18:0x005a, B:19:0x0060, B:21:0x0064, B:25:0x006d, B:16:0x0054), top: B:30:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C481180InB LIZ(java.lang.String r10) {
        /*
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            kotlin.Lazy<org.json.JSONObject> r0 = com.minigame.merge.miniapp.MiniGameCloudSettings.LIZ
            java.lang.Object r1 = r0.getValue()
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            r2 = 0
            if (r1 == 0) goto L18
            java.lang.String r0 = "appsConfig"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 != 0) goto L1d
        L18:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L1d:
            java.lang.String r6 = ""
            r5 = 0
            org.json.JSONObject r9 = r0.optJSONObject(r10)     // Catch: java.lang.Exception -> L71
            if (r9 == 0) goto L53
            java.lang.String r0 = "switch"
            boolean r0 = r9.optBoolean(r0)     // Catch: java.lang.Exception -> L71
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L71
            java.lang.String r0 = "sceneList"
            org.json.JSONArray r7 = r9.optJSONArray(r0)     // Catch: java.lang.Exception -> L71
            if (r7 == 0) goto L54
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> L71
            r4.<init>()     // Catch: java.lang.Exception -> L71
            int r3 = r7.length()     // Catch: java.lang.Exception -> L71
            r2 = 0
        L42:
            if (r2 >= r3) goto L5a
            java.lang.String r1 = r7.optString(r2)     // Catch: java.lang.Exception -> L71
            java.lang.String r0 = "it.optString(i)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L71
            r4.add(r1)     // Catch: java.lang.Exception -> L71
            int r2 = r2 + 1
            goto L42
        L53:
            r8 = r2
        L54:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L71
            if (r9 == 0) goto L60
        L5a:
            java.lang.String r0 = "gameId"
            java.lang.String r2 = r9.optString(r0)     // Catch: java.lang.Exception -> L71
        L60:
            X.0InB r1 = new X.0InB     // Catch: java.lang.Exception -> L71
            if (r8 == 0) goto L69
            boolean r0 = r8.booleanValue()     // Catch: java.lang.Exception -> L71
            goto L6a
        L69:
            r0 = 0
        L6a:
            if (r2 != 0) goto L6d
            r2 = r6
        L6d:
            r1.<init>(r10, r0, r4, r2)     // Catch: java.lang.Exception -> L71
            return r1
        L71:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.mi.me.m.AppCloudConfig$Companion"
            java.lang.String r0 = "fj"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.0InB r1 = new X.0InB
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1.<init>(r10, r5, r0, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C481170InA.LIZ(java.lang.String):X.0InB");
    }
}
