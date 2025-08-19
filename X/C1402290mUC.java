package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0mUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1402290mUC implements IDownloadListener {
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancel ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        IMLog.e("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstStart ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstSuccess ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrepare ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress ");
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" %");
        IMLog.i("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        String url;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed ");
        String errorMessage = null;
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        sb.append(", errorCode: ");
        if (baseException != null) {
            numValueOf = Integer.valueOf(baseException.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", errorMsg: ");
        if (baseException != null) {
            errorMessage = baseException.getErrorMessage();
        }
        sb.append(errorMessage);
        sb.append(' ');
        IMLog.e("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        String url;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetry ");
        String errorMessage = null;
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        sb.append(", last Error Code: ");
        if (baseException != null) {
            numValueOf = Integer.valueOf(baseException.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", Error Message: ");
        if (baseException != null) {
            errorMessage = baseException.getErrorMessage();
        }
        sb.append(errorMessage);
        IMLog.e("IMWidget.Download", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        String url;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetryDelay ");
        String errorMessage = null;
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        sb.append(", last Error Code: ");
        if (baseException != null) {
            numValueOf = Integer.valueOf(baseException.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", Error Message: ");
        if (baseException != null) {
            errorMessage = baseException.getErrorMessage();
        }
        sb.append(errorMessage);
        IMLog.e("IMWidget.Download", StringBuilderCache.release(sb));
    }
}
