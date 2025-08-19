package X;

import bytekn.foundation.logger.Log;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13W7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13W7 {
    public static boolean LIZIZ;
    public static final C13W7 LIZ = new C13W7();
    public static final Map<String, Boolean> LIZJ = new ConcurrentHashMap();
    public static final Map<String, Integer> LIZLLL = new ConcurrentHashMap();
    public static final IPluginService LJ = OldPluginService.createIPluginServicebyMonsterPlugin(false);

    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ() {
        /*
            bytekn.foundation.logger.Log r7 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.String r0 = "usePlugin"
            java.lang.String r6 = "VideoCachePluginUtils"
            r7.d(r6, r0)
            X.13W7 r8 = X.C13W7.LIZ
            r8.getClass()
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            r5 = 1
            java.lang.String r0 = "enable_videocache_plugin"
            r2 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r1.getBooleanValue(r5, r0, r2, r5)
            r4 = 0
            if (r0 != 0) goto L92
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "enable_load_mdl_v2_plugin"
            boolean r0 = r1.getBooleanValue(r5, r0, r2, r5)
            if (r0 != 0) goto L92
            r0 = 0
        L2b:
            java.lang.String r3 = "com.ss.android.ugc.aweme.videocache_v2"
            if (r0 == 0) goto L90
            r8.getClass()
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r0 = X.C13W7.LJ
            if (r0 == 0) goto L8e
            boolean r2 = r0.checkPluginInstalled(r3)
        L3a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isPluginInstalled,checkInstallResult = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.d(r6, r0)
            if (r2 == 0) goto L90
        L4f:
            X.C13W7.LIZIZ = r5
            if (r5 == 0) goto L8d
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r0 = X.C13W7.LJ
            if (r0 == 0) goto L5a
            r0.preload(r3)
        L5a:
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()
            java.lang.String r1 = "errorCode"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.addValuePair(r1, r0)
            java.lang.String r1 = "isFirst"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.addValuePair(r1, r0)
            java.lang.String r0 = "packageName"
            r2.addValuePair(r0, r3)
            org.json.JSONObject r1 = r2.build()
            java.lang.String r0 = "videocache_pluginv2"
            X.C1271630j5S.monitorCommonLog(r0, r0, r1)
            java.lang.String r0 = "videocache_plugin_status"
            java.lang.String r2 = "com.ss.android.ugc.aweme.video.preload.VideoCachePluginUtils"
            java.lang.String r3 = "com.ss.android.ugc.aweme.video.preload.VideoCachePluginUtils"
            java.lang.String r4 = "usePlugin"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
        L8d:
            return
        L8e:
            r2 = 0
            goto L3a
        L90:
            r5 = 0
            goto L4f
        L92:
            r0 = 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13W7.LIZIZ():void");
    }

    public static void LIZ(final String soName) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZLLL;
        Integer num = (Integer) concurrentHashMap.get(soName);
        if (num != null) {
            concurrentHashMap.put(soName, Integer.valueOf(num.intValue() + 1));
        } else {
            concurrentHashMap.put(soName, 1);
        }
        Hive hive = Hive.INSTANCE;
        hive.getClass();
        boolean zLIZJ = Hive.LIZJ("com.ss.android.ugc.aweme.videocache_v2");
        boolean zIsSoReady = hive.isSoReady(soName);
        Log.INSTANCE.d("VideoCachePluginUtils", "loadlib so name = " + soName + " ,  isPluginReady = " + zLIZJ + " ,isSoReady = " + zIsSoReady + " ,delayLoadP2PLib = " + PlayerSettingCenter.getDelayLoadP2PLib() + ",load count = " + concurrentHashMap.get(soName));
        C2319051FjI c2319051FjILoadLibrary = Hive.LIZ().loadLibrary(soName, "default");
        c2319051FjILoadLibrary.addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.13W6
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) throws Exception {
                ((ConcurrentHashMap) C13W7.LIZJ).put(soName, Boolean.TRUE);
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadlib so name = ");
                sb.append(soName);
                sb.append(" , success, track = ");
                sb.append(str);
                sb.append(' ');
                log.d("VideoCachePluginUtils", StringBuilderCache.release(sb));
                TTVideoEngine.startDataLoaderPcdn();
            }
        });
        c2319051FjILoadLibrary.addOnFail(new PluginLoadFailCallback() { // from class: X.13W5
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num2, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num2, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                ((ConcurrentHashMap) C13W7.LIZJ).put(soName, Boolean.FALSE);
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadlib so name = ");
                sb.append(soName);
                sb.append(" , fail, track = ");
                sb.append(str);
                sb.append(", typeCode = ");
                sb.append(i);
                sb.append(' ');
                log.d("VideoCachePluginUtils", StringBuilderCache.release(sb));
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) C13W7.LIZLLL;
                Intrinsics.checkNotNull(concurrentHashMap2.get(soName));
                if (((Number) r0).intValue() - 1 < PlayerSettingCenter.getLoadP2pRetryCount()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadlib so name = ");
                    sb2.append(soName);
                    sb2.append(" , again, load count = ");
                    sb2.append(concurrentHashMap2.get(soName));
                    sb2.append(", retry count = ");
                    sb2.append(PlayerSettingCenter.getLoadP2pRetryCount());
                    log.d("VideoCachePluginUtils", StringBuilderCache.release(sb2));
                    C13W7 c13w7 = C13W7.LIZ;
                    String str2 = soName;
                    c13w7.getClass();
                    C13W7.LIZ(str2);
                }
            }
        });
        StringBuilder sb = new StringBuilder("loadLib-");
        sb.append(soName);
        sb.append('-');
        sb.append(concurrentHashMap.get(soName));
        c2319051FjILoadLibrary.justPrepare(sb.toString());
    }
}
