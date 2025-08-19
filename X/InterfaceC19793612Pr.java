package X;

import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.12Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19793612Pr {
    void onCanceled(DownloadInfo downloadInfo);

    void onFailed(BaseException baseException);

    void onPause(DownloadInfo downloadInfo);

    void onPrepare(DownloadInfo downloadInfo);

    void onProgress(float f);

    void onStart(DownloadInfo downloadInfo);

    void onSuccess(String str);
}
