package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021N {
    public static final boolean LIZ;
    public static final long LIZIZ;
    public static final long LIZJ;
    public static final String LIZLLL;
    public static final boolean LJ;

    /* JADX WARN: Removed duplicated region for block: B:8:0x003f A[PHI: r2
      0x003f: PHI (r2v7 org.json.JSONObject) = (r2v5 org.json.JSONObject), (r2v3 org.json.JSONObject) binds: [B:7:0x003d, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        /*
            X.021N r0 = new X.021N
            r0 = 120000(0x1d4c0, double:5.9288E-319)
            X.C021N.LIZIZ = r0
            r5 = 60000(0xea60, double:2.9644E-319)
            X.C021N.LIZJ = r5
            java.lang.String r9 = "gte"
            X.C021N.LIZLLL = r9
            r3 = 1
            X.C021N.LJ = r3
            com.bytedance.bdp.bdpbase.manager.BdpManager r4 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService> r2 = com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r2 = r4.getService(r2)
            com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService r2 = (com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService) r2
            java.lang.String r8 = "bdp_android_minigame_game_fps_control_ab"
            org.json.JSONObject r2 = r2.getSettingJson(r8)
            r10 = 0
            java.lang.String r4 = "MinigameGameFpsController"
            if (r2 == 0) goto L30
            int r7 = r2.length()
            if (r7 != 0) goto L3f
        L30:
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.String r2 = "get host settings null"
            r7[r10] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r7)
            org.json.JSONObject r2 = com.tt.miniapp.settings.data.MiniAppSettingsHelper.getSettings(r8)
            if (r2 == 0) goto L77
        L3f:
            java.lang.String r8 = "control_enable"
            boolean r7 = X.C021N.LIZ
            boolean r7 = r2.optBoolean(r8, r7)
            X.C021N.LIZ = r7
            java.lang.String r7 = "sampling_interval_ms"
            org.json.JSONObject r8 = r2.optJSONObject(r7)
            if (r8 == 0) goto L62
            java.lang.String r7 = "for_debug"
            long r0 = r8.optLong(r7, r0)
            X.C021N.LIZIZ = r0
            java.lang.String r0 = "for_release"
            long r0 = r8.optLong(r0, r5)
            X.C021N.LIZJ = r0
        L62:
            java.lang.String r0 = "collect_condition"
            java.lang.String r1 = r2.optString(r0, r9)
            java.lang.String r0 = "config.optString(\"collec…ition\", collectCondition)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.C021N.LIZLLL = r1
            java.lang.String r0 = "background_collect_enable"
            boolean r0 = r2.optBoolean(r0, r3)
            X.C021N.LJ = r0
        L77:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "controlEnable: "
            r2.append(r0)
            boolean r0 = X.C021N.LIZ
            r2.append(r0)
            java.lang.String r0 = ", samplingIntervalMsForDebug: "
            r2.append(r0)
            long r0 = X.C021N.LIZIZ
            r2.append(r0)
            java.lang.String r0 = ", samplingIntervalMsForRelease: "
            r2.append(r0)
            long r0 = X.C021N.LIZJ
            r2.append(r0)
            java.lang.String r0 = ", collectCondition: "
            r2.append(r0)
            java.lang.String r0 = X.C021N.LIZLLL
            r2.append(r0)
            java.lang.String r0 = ", backgroundCollectEnable: "
            r2.append(r0)
            boolean r0 = X.C021N.LJ
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3[r10] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C021N.<clinit>():void");
    }

    public static boolean LIZ(Number value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(LIZLLL, "gt")) {
            if (value instanceof Float) {
                if (value.floatValue() <= 0.0f) {
                    return false;
                }
            } else if (value instanceof Integer) {
                if (value.intValue() <= 0) {
                    return false;
                }
            } else if (value instanceof Long) {
                if (value.longValue() <= 0) {
                    return false;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canCollect receive unsupported type: ");
                sb.append(value.getClass());
                BdpLogger.e("MinigameGameFpsController", StringBuilderCache.release(sb));
            }
            return true;
        }
        if (value instanceof Float) {
            if (value.floatValue() < 0.0f) {
                return false;
            }
        } else if (value instanceof Integer) {
            if (value.intValue() < 0) {
                return false;
            }
        } else if (value instanceof Long) {
            if (value.longValue() < 0) {
                return false;
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canCollect receive unsupported type: ");
            sb2.append(value.getClass());
            BdpLogger.e("MinigameGameFpsController", StringBuilderCache.release(sb2));
        }
        return true;
    }
}
