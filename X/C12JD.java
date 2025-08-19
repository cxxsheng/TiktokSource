package X;

import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.socialbase.downloader.downloader.ITTNetHandler;
import com.ss.android.socialbase.downloader.exception.DownloadTTNetException;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.ttnet.IDownloadApi;

/* renamed from: X.12JD, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12JD implements ITTNetHandler {
    public final C12JE a = new C12JE(this);

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final void enableTTNetLogger() {
        this.a.enableTTNetLogger();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final IDownloadHttpService getTTNetDownloadHttpService() {
        return this.a.getTTNetDownloadHttpService();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final boolean isTTNetEnable() {
        this.a.getClass();
        return C12JE.b;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final int getResponseCode(Throwable th) {
        return this.a.getResponseCode(th);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final void stopThrottle(String[] strArr) {
        this.a.stopThrottle(strArr);
    }

    public IDownloadApi LIZ(String str) {
        return (IDownloadApi) RetrofitUtils.createSsService(str, IDownloadApi.class);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final void startThrottle(String[] strArr, long j) {
        this.a.startThrottle(strArr, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final DownloadTTNetException translateTTNetException(Throwable th, String str) {
        return this.a.translateTTNetException(th, str);
    }
}
