package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0POS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0POS {
    public static int LIZ;

    public static void LIZ(String url, final C1424460n3x c1424460n3x, final C1424470n3y c1424470n3y, int i) {
        boolean z;
        final String strRelease;
        if ((i & 2) != 0) {
            c1424460n3x = null;
        }
        if ((i & 4) != 0) {
            c1424470n3y = null;
        }
        Intrinsics.checkNotNullParameter(url, "url");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1621630sBy.LJI()).getAbsolutePath();
        if (url.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LIZ++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(LIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"/"}, false, 0, 6, (Object) null);
            int size = listSplit$default.size() - 1;
            while (true) {
                if (-1 < size) {
                    strRelease = (String) listSplit$default.get(size);
                    if (strRelease.length() > 0) {
                        break;
                    } else {
                        size--;
                    }
                } else {
                    LIZ++;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(System.currentTimeMillis());
                    sb2.append('_');
                    sb2.append(LIZ);
                    strRelease = StringBuilderCache.release(sb2);
                    break;
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath);
        sb3.append(File.separator);
        sb3.append(strRelease);
        final String strRelease2 = StringBuilderCache.release(sb3);
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(url);
        downloadTaskWith.name(strRelease);
        downloadTaskWith.savePath(absolutePath);
        downloadTaskWith.retryCount(3);
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0POU
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String targetFilePath;
                super.onSuccessed(downloadInfo);
                C0POV c0pov = c1424460n3x;
                if (c0pov != null) {
                    String str = strRelease;
                    if (downloadInfo == null || (targetFilePath = downloadInfo.getTargetFilePath()) == null) {
                        targetFilePath = strRelease2;
                    }
                    c0pov.LIZ(str, targetFilePath);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String targetFilePath;
                super.onFailed(downloadInfo, baseException);
                C0POV c0pov = c1424460n3x;
                if (c0pov != null) {
                    String str = strRelease;
                    if (downloadInfo == null || (targetFilePath = downloadInfo.getTargetFilePath()) == null) {
                        targetFilePath = strRelease2;
                    }
                    c0pov.onFail(str, targetFilePath);
                }
            }
        });
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0POT
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String targetFilePath;
                super.onSuccessed(downloadInfo);
                C0POV c0pov = c1424470n3y;
                if (c0pov != null) {
                    String str = strRelease;
                    if (downloadInfo == null || (targetFilePath = downloadInfo.getTargetFilePath()) == null) {
                        targetFilePath = strRelease2;
                    }
                    c0pov.LIZ(str, targetFilePath);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException e) {
                String targetFilePath;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFailed(downloadInfo, e);
                C0POV c0pov = c1424470n3y;
                if (c0pov != null) {
                    String str = strRelease;
                    if (downloadInfo == null || (targetFilePath = downloadInfo.getTargetFilePath()) == null) {
                        targetFilePath = strRelease2;
                    }
                    c0pov.onFail(str, targetFilePath);
                }
            }
        });
        downloadTaskWith.download();
    }
}
