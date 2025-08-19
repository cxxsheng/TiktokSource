package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0zSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901230zSw implements InterfaceC420540GUf {
    @Override // X.InterfaceC420540GUf
    public final void initDownloadableModel() {
        C2317371Fga.LIZLLL(true);
    }

    public static String LIZIZ(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return "";
        }
        String savePath = downloadInfo.getSavePath();
        if (savePath != null && StringsKt__StringsJVMKt.endsWith$default(savePath, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(downloadInfo.getSavePath());
            sb.append(downloadInfo.getName());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(downloadInfo.getSavePath());
        sb2.append(File.separator);
        sb2.append(downloadInfo.getName());
        return StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC420540GUf
    public final void LIZ(String url, String filePath, String fileName, String fileMd5, final C420590GUk c420590GUk) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
        DownloadTask downloadTaskWith = BaseDownloader.with(C2268221DjV.LIZIZ());
        downloadTaskWith.url(url);
        downloadTaskWith.savePath(filePath);
        downloadTaskWith.name(fileName);
        downloadTaskWith.md5(fileMd5);
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0zSx
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
                InterfaceC1901250zSy interfaceC1901250zSy = c420590GUk;
                if (interfaceC1901250zSy != null) {
                    interfaceC1901250zSy.onStart();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                long totalBytes;
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    downloadInfo.getCurBytes();
                    totalBytes = downloadInfo.getTotalBytes();
                } else {
                    totalBytes = 100;
                }
                InterfaceC1901250zSy interfaceC1901250zSy = c420590GUk;
                if (interfaceC1901250zSy != null) {
                    interfaceC1901250zSy.onProgress(totalBytes);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String url2;
                super.onSuccessed(downloadInfo);
                InterfaceC1901250zSy interfaceC1901250zSy = c420590GUk;
                if (interfaceC1901250zSy != null) {
                    if (downloadInfo == null || (url2 = downloadInfo.getUrl()) == null) {
                        url2 = "";
                    }
                    this.getClass();
                    interfaceC1901250zSy.onSuccess(url2, C1901230zSw.LIZIZ(downloadInfo));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String errorMessage;
                super.onFailed(downloadInfo, baseException);
                InterfaceC1901250zSy interfaceC1901250zSy = c420590GUk;
                if (interfaceC1901250zSy != null) {
                    Integer numValueOf = null;
                    if (baseException != null) {
                        errorMessage = baseException.getErrorMessage();
                        numValueOf = Integer.valueOf(baseException.getErrorCode());
                    } else {
                        errorMessage = null;
                    }
                    interfaceC1901250zSy.LIZ(baseException, numValueOf, errorMessage);
                }
            }
        });
        downloadTaskWith.download();
    }
}
