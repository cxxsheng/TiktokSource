package X;

import Y.ARunnableS45S1200000_46;
import Y.ARunnableS55S1100000_46;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.1A8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2178841A8x implements C1A9R {
    public static volatile Method LIZIZ;
    public static volatile Method LIZJ;
    public static volatile Method LIZLLL;
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public Context LIZ;

    static {
        LIZIZ();
    }

    public static void LIZIZ() {
        if (LIZIZ == null || LIZJ == null || LIZLLL == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.applog.AppLog");
                LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getCurrentSessionId", new Class[0]);
                LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("recordMiscLog", Context.class, String.class, JSONObject.class);
                LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getMethod("onEventV3", String.class, JSONObject.class);
                LJ.set(1);
                TTVideoEngineLog.i("AppLogEngineUploader", "upload AppLog Success!");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.app28", "gmetfappl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("upload error (AppLog)");
                    sb.append(e);
                    TTVideoEngineLog.e("AppLogEngineUploader", StringBuilderCache.release(sb));
                }
            }
        }
        if (LIZIZ == null || LIZJ == null || LIZLLL == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.applog.AppLog");
                LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("getSessionId", new Class[0]);
                LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("onMiscEvent", String.class, JSONObject.class);
                LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("onEventV3", String.class, JSONObject.class);
                LJ.set(2);
                TTVideoEngineLog.i("AppLogEngineUploader", "upload BDTracker Success!");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.tt.log.app28", "gmetfbdtra7", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("upload error (bdtracker)");
                    sb2.append(e2);
                    TTVideoEngineLog.e("AppLogEngineUploader", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    @Override // X.C1A9R
    public final void LIZ(String str, JSONObject jSONObject) {
        if (str != null && jSONObject != null) {
            C1C7B.LIZ(new ARunnableS55S1100000_46(jSONObject, str, 1), PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEventV2, invalid parameter, event: ");
            sb.append(str);
            sb.append(", ");
            sb.append(jSONObject);
            TTVideoEngineLog.e("AppLogEngineUploader", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1A9R
    public void onEvent(String str, JSONObject jSONObject) {
        if (str != null && jSONObject != null) {
            C1C7B.LIZ(new ARunnableS45S1200000_46(this, jSONObject, str, 2), PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent, invalid parameter, event: ");
        sb.append(str);
        sb.append(", ");
        sb.append(jSONObject);
        TTVideoEngineLog.e("AppLogEngineUploader", StringBuilderCache.release(sb));
    }
}
