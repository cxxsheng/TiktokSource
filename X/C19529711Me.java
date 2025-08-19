package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.11Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19529711Me {
    public static volatile C19529711Me LIZLLL;
    public long LIZ;
    public final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();
    public HashMap<String, Integer> LIZJ = new HashMap<>();

    public C19529711Me() {
        new CopyOnWriteArrayList();
    }

    public static C19529711Me LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C19529711Me.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C19529711Me();
                }
            }
        }
        return LIZLLL;
    }

    public final int LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (this.LIZJ == null) {
            this.LIZJ = new HashMap<>();
        }
        if (!this.LIZJ.containsKey(str)) {
            return 0;
        }
        return this.LIZJ.get(str).intValue();
    }

    public static void LIZ(DownloadInfo downloadInfo) {
        if (downloadInfo == null || DownloadSetting.obtain(downloadInfo.getId()).optInt("delete_file_after_install", 0) == 0) {
            return;
        }
        try {
            String targetFilePath = downloadInfo.getTargetFilePath();
            if (TextUtils.isEmpty(targetFilePath)) {
                return;
            }
            File file = new File(targetFilePath);
            if (file.isFile() && file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.opt.DownloadOptimizationManager", "deleteFileWhenInstall", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
