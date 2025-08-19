package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jZ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289960jZ1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String event) {
        C1289970jZ2 c1289970jZ2;
        ArrayList<String> arrayListLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        ILiveService liveService = TTLiveService.getLiveService();
        String string = null;
        if (liveService != null && (c1289970jZ2 = (C1289970jZ2) liveService.getLiveSettingValue("live_preview_enable_live_trace", new C1289970jZ2())) != null && (arrayListLIZJ = c1289970jZ2.LIZJ()) != null && arrayListLIZJ.contains(event)) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j = jCurrentTimeMillis - 1800;
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALogConfig").getMethod("getLogDirPath", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getDeclaredField("sConfig").get(null), new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mon.liv294", "galdir", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ApmAgent.activeUploadAlog(string, j, jCurrentTimeMillis, "live", new IALogActiveUploadObserver() { // from class: X.02bp
                @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                public final void flushAlogDataToFile() {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getMethod("asyncFlush", new Class[0]), null, new Object[]{new Object()});
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mon.liv294", "flual", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th2);
                    }
                }
            });
        }
    }
}
