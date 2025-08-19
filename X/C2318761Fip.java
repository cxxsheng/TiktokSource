package X;

import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318761Fip {
    public static void LIZ(final C2318771Fiq param, final Function1 callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download param = ");
        sb.append(param);
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        try {
            DownloadTask downloadTaskWith = BaseDownloader.with(C563620Lwr.LIZ());
            downloadTaskWith.url(param.LIZ);
            downloadTaskWith.savePath(param.LIZIZ);
            downloadTaskWith.mimeType(param.LJ);
            downloadTaskWith.name(param.LIZLLL);
            downloadTaskWith.monitorScene("accessibilityLib_rfile");
            downloadTaskWith.setCacheLifeTimeMax(604800L);
            downloadTaskWith.showNotification(param.LJFF);
            downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.1Fio
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    if (downloadInfo == null) {
                        Function1<String, Unit> function1 = callback;
                        AccessibilityCommonToolExtKt.LJ("downloadInfo is null");
                        function1.invoke(null);
                        return;
                    }
                    String targetFilePath = downloadInfo.getTargetFilePath();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download ");
                    sb2.append(param.LIZLLL);
                    sb2.append(" file success, filePath = ");
                    sb2.append(targetFilePath);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                    if (targetFilePath != null && targetFilePath.length() != 0) {
                        callback.invoke(targetFilePath);
                    } else {
                        AccessibilityCommonToolExtKt.LJ("filePath is null or empty");
                        callback.invoke(null);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    super.onFailed(downloadInfo, baseException);
                    AccessibilityCommonToolExtKt.LJ("download raw_r_accessibility.txt file failed");
                    callback.invoke(null);
                }
            });
            downloadTaskWith.download();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.sub3.dow63", "dow", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Try exception occur ");
            sb2.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
            AccessibilityCommonToolExtKt.LJ("download raw_r_accessibility.txt file failed");
            callback.invoke(null);
        }
    }
}
