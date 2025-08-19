package X;

import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadStartCallback;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456720ntz {
    public final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(final String url, final InterfaceC1456780nu5 callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start download,url:");
        sb.append(url);
        ALogger.i("BroadcastDownloadManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DigestUtils.md5Hex(Uri.parse(url).getPath()));
        sb2.append(".png");
        String strRelease = StringBuilderCache.release(sb2);
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(url);
        downloadTaskWith.name(strRelease);
        StringBuilder sb3 = StringBuilderCache.get();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C0HJU.LIZ(C1621630sBy.LJI()).getPath());
        String str = File.separator;
        sb4.append(str);
        sb4.append("live_effect");
        sb3.append(StringBuilderCache.release(sb4));
        sb3.append(str);
        downloadTaskWith.savePath(StringBuilderCache.release(sb3));
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0nty
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                if (downloadInfo != null) {
                    InterfaceC1456780nu5 interfaceC1456780nu5 = callback;
                    String str2 = url;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(downloadInfo.getSavePath());
                    sb5.append(downloadInfo.getName());
                    interfaceC1456780nu5.LIZ(str2, StringBuilderCache.release(sb5));
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(url);
                sb6.append(" download success");
                ALogger.i("BroadcastDownloadManager", StringBuilderCache.release(sb6));
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String message;
                String message2;
                super.onFailed(downloadInfo, baseException);
                InterfaceC1456780nu5 interfaceC1456780nu5 = callback;
                if (baseException == null || (message = baseException.getMessage()) == null) {
                    message = "no error message";
                }
                interfaceC1456780nu5.error(message);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(url);
                sb5.append(" download fail,message is ");
                if (baseException != null) {
                    message2 = baseException.getMessage();
                } else {
                    message2 = null;
                }
                sb5.append(message2);
                ALogger.i("BroadcastDownloadManager", StringBuilderCache.release(sb5));
            }
        });
        downloadTaskWith.asyncDownload(new IDownloadStartCallback() { // from class: X.0nu2
            @Override // com.ss.android.socialbase.downloader.downloader.IDownloadStartCallback
            public final void onStart(int i) {
                this.LIZ.LIZ.put(url, Integer.valueOf(i));
            }
        });
    }
}
