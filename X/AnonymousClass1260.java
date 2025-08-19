package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.1260, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1260 {
    public static final List<String> LIZ = new SettingKey<C963570b4a>() { // from class: X.129j
        {
            new C963570b4a();
            new C963570b4a();
        }
    }.getValue().LIZ();
    public static JSONObject LIZIZ = new JSONObject();

    /* JADX WARN: Removed duplicated region for block: B:48:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0009 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(java.lang.String r7) throws org.json.JSONException {
        /*
            java.util.List<java.lang.String> r0 = X.AnonymousClass1260.LIZ
            r4 = 1
            if (r0 == 0) goto Ld9
            java.util.Iterator r6 = r0.iterator()
        L9:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ld9
            java.lang.Object r5 = r6.next()
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L9
            int r0 = r5.length()
            if (r0 == 0) goto L9
            com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey r3 = new com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey
            java.lang.Class<com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig> r2 = com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig.class
            com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig r1 = new com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig
            r1.<init>()
            java.lang.String r0 = "云游戏性能配置实验"
            r3.<init>(r5, r2, r1, r0)
            java.lang.Object r2 = X.C197388124p.LIZIZ(r3)
            com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig r2 = (com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig) r2
            java.util.Map r0 = r2.getPkg2config()
            if (r0 == 0) goto L9
            java.lang.String r1 = com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext.LIZLLL(r7)
            java.util.Map r0 = r2.getPkg2config()
            if (r0 == 0) goto Lba
            boolean r0 = r0.containsKey(r1)
            if (r0 != r4) goto Lba
            X.C197388124p.LIZ(r3, r7)
            java.util.Map r0 = r2.getPkg2config()
            if (r0 == 0) goto L9
            java.lang.Object r3 = r0.get(r1)
            com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig$PerformanceConfig r3 = (com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig.PerformanceConfig) r3
        L56:
            if (r3 == 0) goto L9
            int r0 = r3.getExpectKbps()
            if (r0 <= 0) goto Ld9
            int r0 = r3.getExpectFps()
            if (r0 <= 0) goto Ld9
            java.lang.String r0 = r3.getExpectResolution()
            int r0 = r0.length()
            if (r0 == 0) goto Ld9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "config "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "CGPerformanceConfigHelper"
            X.C1EWE.LIZIZ(r1, r0, r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "expect_kbps"
            int r0 = r3.getExpectKbps()
            r2.put(r1, r0)
            java.lang.String r1 = "expect_fps"
            int r0 = r3.getExpectFps()
            r2.put(r1, r0)
            java.lang.String r1 = "expect_resolution"
            java.lang.String r0 = r3.getExpectResolution()
            r2.put(r1, r0)
            java.lang.String r0 = r3.LIZ()
            int r0 = r0.length()
            if (r0 <= 0) goto Lb7
            java.lang.String r1 = "expect_pod_type"
            java.lang.String r0 = r3.LIZ()
            r2.put(r1, r0)
        Lb7:
            X.AnonymousClass1260.LIZIZ = r2
            return r2
        Lba:
            java.util.Map r0 = r2.getPkg2config()
            java.lang.String r1 = "all"
            if (r0 == 0) goto L9
            boolean r0 = r0.containsKey(r1)
            if (r0 != r4) goto L9
            X.C197388124p.LIZ(r3, r7)
            java.util.Map r0 = r2.getPkg2config()
            if (r0 == 0) goto L9
            java.lang.Object r3 = r0.get(r1)
            com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig$PerformanceConfig r3 = (com.bytedance.android.gamecp.host_api.model.abtest.GcpConfig.PerformanceConfig) r3
            goto L56
        Ld9:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1260.LIZ(java.lang.String):org.json.JSONObject");
    }
}
