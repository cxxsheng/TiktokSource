package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19720311yw extends AbsDownloadListener {
    public final String a;

    public AbstractC19720311yw(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.a = tag;
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
        super.onCanceled(downloadInfo);
        LIZ("onCanceled");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        super.onFirstStart(downloadInfo);
        LIZ("onFirstStart");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        super.onFirstSuccess(downloadInfo);
        LIZ("onFirstSuccess");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener
    public final void onIntercept(DownloadInfo downloadInfo) {
        super.onIntercept(downloadInfo);
        LIZ("onIntercept");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        super.onPause(downloadInfo);
        LIZ("onPause");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        super.onPrepare(downloadInfo);
        LIZ("onPrepare");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        super.onStart(downloadInfo);
        LIZ("onStart");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        super.onSuccessed(downloadInfo);
        LIZ("onSuccessed");
    }

    public final void LIZ(String str) {
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" -- ");
        sb.append(str);
        c1dqsLJIIJ.d(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        Long lValueOf;
        super.onProgress(downloadInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress ");
        Long lValueOf2 = null;
        if (downloadInfo != null) {
            lValueOf = Long.valueOf(downloadInfo.getCurBytes());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append('/');
        if (downloadInfo != null) {
            lValueOf2 = Long.valueOf(downloadInfo.getTotalBytes());
        }
        sb.append(lValueOf2);
        LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        super.onFailed(downloadInfo, baseException);
        LIZ("onFailed");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        super.onRetry(downloadInfo, baseException);
        LIZ("onRetry");
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        super.onRetryDelay(downloadInfo, baseException);
        LIZ("onRetryDelay");
    }
}
