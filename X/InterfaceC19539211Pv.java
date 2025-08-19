package X;

import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.11Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19539211Pv {
    void LIZ(C11UM c11um);

    void LIZIZ(DownloadInfo downloadInfo);

    void LIZJ(DownloadInfo downloadInfo, BaseException baseException);

    void onCanceled(DownloadInfo downloadInfo);

    void onInstalled(DownloadInfo downloadInfo, String str);
}
