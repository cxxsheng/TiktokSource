package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.166t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207636166t {
    public static void LJ(DownloadInfo downloadInfo) {
        String url;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onSuccess ");
        if (downloadInfo != null) {
            url = downloadInfo.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(DownloadInfo downloadInfo) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onProgress ");
        if (downloadInfo != null) {
            numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" %");
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }

    public static void LIZJ(DownloadInfo downloadInfo, BaseException baseException) {
        String url;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onRetry ");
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
        C1053000dOp.LJ(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(DownloadInfo downloadInfo, BaseException baseException) {
        String url;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onRetryDelay ");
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
        C1053000dOp.LJ(StringBuilderCache.release(sb));
    }

    public static void LIZ(DownloadInfo downloadInfo, BaseException baseException) {
        String url;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download->onFailed ");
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
        C1053000dOp.LJ(StringBuilderCache.release(sb));
    }
}
