package X;

import Y.ACallableS216S0000000_10;
import android.app.ActivityManager;
import android.os.Build;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.net.URL;
import java.util.HashMap;
import java.util.jar.JarFile;

/* renamed from: X.0jH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278880jH9 {
    public static HashMap<URL, JarFile> LIZ;

    public static void LIZ() {
        LIZIZ(10);
    }

    public static void LIZIZ(int i) {
        try {
            ActivityManager activityManager = (ActivityManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            int i2 = (int) ((memoryInfo.availMem / 1024) / 1024);
            StringBuilder sb = new StringBuilder();
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            sb.append(appMonitor.getCurrentActivity().getClass().getName());
            sb.append("   freeMem :");
            sb.append(i2);
            CrashlyticsWrapper.log(sb.toString());
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("memoryLevel", Integer.valueOf(i));
            eventJsonBuilderNewBuilder.addValuePair("page", appMonitor.getCurrentActivity().getClass().getName());
            eventJsonBuilderNewBuilder.addValuePair("freeMemory", Integer.valueOf(i2));
            TerminalMonitor.monitorCommonLog("TYPE_TRIM_MEMORY", eventJsonBuilderNewBuilder.build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tri1", "lcuac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (Lighten.LIZLLL) {
            Lighten.LIZ.trimMemory(i);
        }
        C1027220cjF.LIZIZ().onTrimMemory(i);
        IDanmakuService.LIZ.getInstance().F();
        if (Build.VERSION.SDK_INT <= 23) {
            Task.callInBackground(new ACallableS216S0000000_10(1));
        }
        if (5 == i) {
            CrashlyticsWrapper.log("trimMemory : Activity.TRIM_MEMORY_RUNNING_MODERATE");
            System.gc();
            return;
        }
        if (10 == i) {
            CrashlyticsWrapper.log("trimMemory : Activity.TRIM_MEMORY_RUNNING_LOW");
            System.gc();
        } else {
            if (40 == i) {
                CrashlyticsWrapper.log("trimMemory : Activity.TRIM_MEMORY_BACKGROUND");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trimMemory level:");
            sb2.append(i);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
        }
    }
}
