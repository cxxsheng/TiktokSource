package X;

import Y.AContinuationS315S0200000_35;
import bolts.Task;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.0wl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797200wl9 implements INotificationClickCallback {
    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public final boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public final boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) {
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public final boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
        Task.delay(500L).continueWith(new AContinuationS315S0200000_35(null, downloadInfo, 1), Task.UI_THREAD_EXECUTOR);
        return false;
    }
}
