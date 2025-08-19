package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.1Flq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320631Flq extends AbsDownloadListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ CountDownLatch d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ int[] g;
    public final /* synthetic */ List h;
    public final /* synthetic */ C2320621Flp i;

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadByDownloaderSdk onCanceled downloadInfo = ");
        sb.append(downloadInfo);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        this.a[0] = false;
        this.d.countDown();
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadByDownloaderSdk onProgress downloadInfo = ");
        sb.append(downloadInfo);
        IMLog.i(StringBuilderCache.release(sb));
        InterfaceC1746370vRA interfaceC1746370vRA = this.i.LIZ;
        if (interfaceC1746370vRA != null) {
            interfaceC1746370vRA.LIZIZ((downloadInfo.getCurBytes() * 1.0f) / downloadInfo.getTotalBytes());
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadByDownloaderSdk onSuccessed downloadInfo = ");
        sb.append(downloadInfo);
        IMLog.i(StringBuilderCache.release(sb));
        this.a[0] = false;
        InterfaceC1746370vRA interfaceC1746370vRA = this.i.LIZ;
        if (interfaceC1746370vRA != null) {
            interfaceC1746370vRA.onSuccess(new File(this.b, this.c).getAbsolutePath(), null);
        }
        this.d.countDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadByDownloaderSdk onFailed e = ");
        sb.append(baseException);
        sb.append(" downloadInfo =");
        sb.append(downloadInfo);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        if (baseException.getErrorCode() == 1047 && !this.e[0]) {
            IMLog.i("getValidResourceUrlWithExpired()");
            IMInternalProxy.get().getUtilService().LJIILIIL("audio", downloadInfo.getUrl(), new InterfaceC2248051Cs4() { // from class: X.1Flr
                @Override // X.InterfaceC2248051Cs4
                public final void LIZ(C408980Fu1 c408980Fu1) {
                    if (c408980Fu1.LIZIZ().isEmpty()) {
                        onFailure(new IllegalStateException("Empty urlList"));
                        return;
                    }
                    C2320631Flq c2320631Flq = this.LIZ;
                    c2320631Flq.a[0] = true;
                    c2320631Flq.e[0] = true;
                    c2320631Flq.f[0] = c408980Fu1.LIZIZ().get(0);
                    this.LIZ.d.countDown();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC2248051Cs4
                public final void onFailure(Throwable th) {
                    C2320631Flq c2320631Flq = this.LIZ;
                    c2320631Flq.a[0] = true;
                    c2320631Flq.e[0] = false;
                    int[] iArr = c2320631Flq.g;
                    int i = iArr[0] + 1;
                    iArr[0] = i;
                    if (i < c2320631Flq.h.size()) {
                        C2320631Flq c2320631Flq2 = this.LIZ;
                        c2320631Flq2.f[0] = c2320631Flq2.h.get(c2320631Flq2.g[0]);
                    } else {
                        InterfaceC1746370vRA interfaceC1746370vRA = this.LIZ.i.LIZ;
                        if (interfaceC1746370vRA != null) {
                            C558610Lom c558610Lom = new C558610Lom(4);
                            c558610Lom.LIZ(-1L);
                            c558610Lom.LIZIZ(th);
                            C558620Lon c558620Lon = c558610Lom.LIZ;
                            c558620Lon.LIZLLL = "downloadByDownloaderSdk";
                            interfaceC1746370vRA.LIZJ(c558620Lon);
                        }
                    }
                    this.LIZ.d.countDown();
                }
            });
            return;
        }
        if (baseException.getErrorCode() == 1047 && this.e[0]) {
            IMLog.LIZJ("getValidResourceUrlWithExpired but new url expired");
        }
        this.a[0] = true;
        int[] iArr = this.g;
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i < this.h.size()) {
            this.f[0] = this.h.get(this.g[0]);
        } else {
            InterfaceC1746370vRA interfaceC1746370vRA = this.i.LIZ;
            if (interfaceC1746370vRA != null) {
                C558610Lom c558610Lom = new C558610Lom(4);
                c558610Lom.LIZ(-1L);
                c558610Lom.LIZIZ(baseException);
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZLLL = "downloadByDownloaderSdk";
                interfaceC1746370vRA.LIZJ(c558620Lon);
            }
        }
        this.d.countDown();
    }

    public C2320631Flq(C2320621Flp c2320621Flp, boolean[] zArr, String str, String str2, CountDownLatch countDownLatch, boolean[] zArr2, String[] strArr, int[] iArr, List list) {
        this.i = c2320621Flp;
        this.a = zArr;
        this.b = str;
        this.c = str2;
        this.d = countDownLatch;
        this.e = zArr2;
        this.f = strArr;
        this.g = iArr;
        this.h = list;
    }
}
