package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0JjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C504250JjI implements IDownloadListener {
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCanceled: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstStart: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstSuccess: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrepare: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccessed: ");
        sb.append(downloadInfo);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed: ");
        sb.append(downloadInfo);
        sb.append(' ');
        sb.append(baseException);
        IMLog.e(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetry: ");
        sb.append(downloadInfo);
        sb.append(' ');
        sb.append(baseException);
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        String str = ShareMergeDownloader.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetryDelay: ");
        sb.append(downloadInfo);
        sb.append(' ');
        sb.append(baseException);
        IMLog.i(str, StringBuilderCache.release(sb));
    }
}
