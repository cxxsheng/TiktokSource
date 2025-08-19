package X;

import O.O;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.iesgurd.settings.SettingsExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* renamed from: X.0qb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560290qb2 {
    public static volatile String LIZ;
    public static Context LIZIZ;
    public static GeckoGlobalConfig LIZJ;

    public static boolean LIZ(String str, final Function0 function0) {
        boolean z;
        SettingsExtra.ProbeInfo probeInfo;
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = appSettingsManagerInst.getGeckoAppSettings();
        if (geckoAppSettings != null && geckoAppSettings.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            LIZIZ("before_random_error_not_enable", str, null);
            return false;
        }
        SettingsExtra settingsExtra = GlobalSettingsManager.LJIIJ;
        if (settingsExtra != null && (probeInfo = settingsExtra.getProbeInfo()) != null) {
            if (probeInfo.getProbeThreshold() <= 0) {
                probeInfo.setProbeThreshold(60);
            }
            int iNextInt = Random.Default.nextInt(0, probeInfo.getProbeThreshold());
            long jCurrentTimeMillis = System.currentTimeMillis();
            GeckoGlobalConfig geckoGlobalConfig = LIZJ;
            if (geckoGlobalConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            int appColdStartTime = (int) ((jCurrentTimeMillis - geckoGlobalConfig.getAppColdStartTime()) / 1000);
            if (appColdStartTime + iNextInt < 60) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delay: ");
                sb.append(iNextInt);
                sb.append(", duration: ");
                sb.append(appColdStartTime);
                LIZIZ("before_random_error_delay_too_short", str, StringBuilderCache.release(sb));
                iNextInt = 60 - appColdStartTime;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delay: ");
            sb2.append(iNextInt);
            sb2.append(", duration: ");
            sb2.append(appColdStartTime);
            LIZIZ("before_random", str, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[gecko probe] request delay:");
            sb3.append(iNextInt);
            sb3.append('s');
            GeckoLogger.LIZ(StringBuilderCache.release(sb3));
            C1560780qbp c1560780qbp = C1560830qbu.LIZ;
            AbstractC1561250qca<Object> abstractC1561250qca = new AbstractC1561250qca<Object>() { // from class: X.0qbc
                @Override // X.AbstractC1561250qca
                public final int LIZIZ() {
                    return 7;
                }

                @Override // X.AbstractC1561250qca
                public final void LIZ() {
                    GeckoLogger.LIZ("[gecko probe] delay task execute");
                    function0.invoke();
                }
            };
            long j = iNextInt * 1000;
            C1570170qqy c1570170qqy = c1560780qbp.LIZ;
            if (j < 0) {
                c1570170qqy.getClass();
                return true;
            }
            c1570170qqy.LIZIZ(abstractC1561250qca, j, 0L);
            return true;
        }
        LIZIZ("before_random_error_no_extra", str, null);
        return false;
    }

    public static void LIZIZ(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", str);
            jSONObject.put("probe", str2);
            if (str3 != null) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, str3);
            }
            C1559850qaK.LIZJ("geckosdk_probe_debug_stats", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.pol3.probe.ProbeManager", "uploadProbeEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GeckoLogger.LJII(O.C("uploadProbeEvent error: ", th.getMessage()), th);
        }
    }
}
