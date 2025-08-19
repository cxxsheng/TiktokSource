package X;

import android.net.Uri;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadStartCallback;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671480QFj implements C07VH, InterfaceC1610706Cg {
    public Disposable b;
    public final ConcurrentHashMap<String, Integer> a = new ConcurrentHashMap<>();
    public boolean c = true;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZ(final C21103517bS callback, final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DigestUtils.md5Hex(Uri.parse(url).getPath()));
        sb.append(".png");
        String strRelease = StringBuilderCache.release(sb);
        this.c = true;
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(url);
        downloadTaskWith.name(strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        String absolutePath = C1621630sBy.LJI().getDir("activity_image", 0).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        sb2.append(absolutePath);
        sb2.append(File.separator);
        downloadTaskWith.savePath(StringBuilderCache.release(sb2));
        downloadTaskWith.monitorScene("activity_image");
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0QFk
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                if (downloadInfo != null) {
                    InterfaceC671510QFm interfaceC671510QFm = callback;
                    String str = url;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(downloadInfo.getSavePath());
                    sb3.append(downloadInfo.getName());
                    interfaceC671510QFm.LIZ(str, StringBuilderCache.release(sb3));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String message;
                super.onFailed(downloadInfo, baseException);
                InterfaceC671510QFm interfaceC671510QFm = callback;
                if (baseException == null || (message = baseException.getMessage()) == null) {
                    message = "no error message";
                }
                interfaceC671510QFm.error(message);
            }
        });
        downloadTaskWith.asyncDownload(new IDownloadStartCallback() { // from class: X.0QFl
            @Override // com.ss.android.socialbase.downloader.downloader.IDownloadStartCallback
            public final void onStart(int i) {
                this.LIZ.a.put(url, Integer.valueOf(i));
            }
        });
    }
}
