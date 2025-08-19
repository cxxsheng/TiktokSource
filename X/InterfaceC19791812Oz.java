package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.12Oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19791812Oz extends IAppDownloadEventListener {
    LifecycleOwner getLifecycleOwner();

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    boolean installIntercept(boolean z);

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    void onAppDownloadCancel(DownloadInfo downloadInfo);

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    void onAppDownloadEvent(int i, String str, int i2, long j);

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    void onAppInstallError(int i, String str, String str2, String str3);

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    void onAppInstalled(Context context, String str);
}
