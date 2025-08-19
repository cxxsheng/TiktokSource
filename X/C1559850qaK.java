package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559850qaK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, JSONObject jSONObject) throws JSONException {
        IStatisticMonitor statisticMonitor;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
        if (globalConfig != null && (statisticMonitor = globalConfig.getStatisticMonitor()) != null) {
            jSONObject.put("params_for_special", "gecko");
            jSONObject.put("os", 0);
            jSONObject.put("sdk_version", "5.2.10.1-bugfix");
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("local_time", jCurrentTimeMillis);
            GeckoGlobalManager geckoGlobalManagerInst2 = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst2, "GeckoGlobalManager.inst()");
            GeckoGlobalConfig globalConfig2 = geckoGlobalManagerInst2.getGlobalConfig();
            if (globalConfig2 != null) {
                jSONObject.put("aid", globalConfig2.getAppId());
                jSONObject.put("dur_from_cold_start", jCurrentTimeMillis - globalConfig2.getAppColdStartTime());
            }
            try {
                statisticMonitor.LIZ(str, jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.iesgurd.sta4.UploadStatistic", "uploadEventWithJson", "java/lang/Throwable", ProfileManager.VERSION);
                GeckoLogger.LJII("UploadStatistic.uploadEventWithJson", th);
            }
        }
    }

    public static void LIZ(EventSubType eventSubType, String str, String str2) {
        new C1560430qbG(eventSubType, (String) null, (String) null, str, str2, 0L).LIZIZ();
    }

    public static void LIZIZ(EventSubType eventSubType, String str, String str2, String str3) {
        new C1560430qbG(eventSubType, str, str2, str3, (String) null, 0L).LIZIZ();
    }
}
