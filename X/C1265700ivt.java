package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0ivt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265700ivt {
    public static volatile C1265700ivt LIZ;

    public static void LIZ(String str, String str2, String str3, List list) {
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real upload alog ");
        sb.append(str3);
        sb.append(": ");
        sb.append(list);
        StringBuilderCache.release(sb);
        try {
            CrashUploader.uploadAlogFiles(UploaderUrl.appendAlogUrlParams(NetConfig.getAlogUploadUrl(), Integer.parseInt(str), str2, appMonitor.getVersionName(), appMonitor.getUpdateVersionCode()), Integer.parseInt(str), str2, str3, list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploadManager", "uploadAlogFile", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
