package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.12OM, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12OM extends IDownloadListener {
    void dr(int i);

    LifecycleOwner getLifecycleOwner();

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onCanceled(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onFailed(DownloadInfo downloadInfo, BaseException baseException);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onFirstStart(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onFirstSuccess(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onPause(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onPrepare(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onProgress(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onRetry(DownloadInfo downloadInfo, BaseException baseException);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onStart(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    void onSuccessed(DownloadInfo downloadInfo);
}
