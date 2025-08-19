package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.lottie.network.FileExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipInputStream;

/* renamed from: X.0zRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900170zRE {
    public final Context LIZ;
    public final String LIZIZ;
    public final C1900140zRB LIZJ;

    public final C1900180zRF LIZ() throws InterruptedException {
        FileExtension fileExtension;
        C1900180zRF<LottieComposition> c1900180zRFLJ;
        boolean z = true;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fetching ");
        sb.append(this.LIZIZ);
        StringBuilderCache.release(sb);
        if (this.LIZIZ.endsWith(".json")) {
            fileExtension = FileExtension.Json;
        } else {
            fileExtension = FileExtension.Zip;
        }
        String strLIZ = C1900140zRB.LIZ(this.LIZIZ, fileExtension, true);
        DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZ);
        downloadTaskWith.url(this.LIZIZ);
        downloadTaskWith.name(strLIZ);
        downloadTaskWith.savePath(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ).getAbsolutePath());
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0KK0
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                countDownLatch.countDown();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                countDownLatch.countDown();
            }
        });
        downloadTaskWith.monitorScene("legacy_lynx_lottie");
        downloadTaskWith.download();
        try {
            countDownLatch.await(3L, TimeUnit.SECONDS);
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ).getAbsolutePath(), strLIZ);
            if (C1900150zRC.LIZ[fileExtension.ordinal()] != 1) {
                c1900180zRFLJ = C1900210zRI.LIZJ(new FileInputStream(new File(file.getAbsolutePath())), this.LIZIZ, true);
            } else {
                c1900180zRFLJ = C1900210zRI.LJ(new ZipInputStream(new FileInputStream(file)), this.LIZIZ);
            }
            if (c1900180zRFLJ.LIZ != null) {
                this.LIZJ.LIZIZ(fileExtension);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Completed fetch from network. Success: ");
            if (c1900180zRFLJ.LIZ == null) {
                z = false;
            }
            sb2.append(z);
            StringBuilderCache.release(sb2);
            return c1900180zRFLJ;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.n.NetworkFetcher", "fetchFromNetworkInternal", "java/lang/InterruptedException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Unable to fetch ");
            sb3.append(this.LIZIZ);
            return new C1900180zRF(new IllegalArgumentException(StringBuilderCache.release(sb3)));
        }
    }

    public C1900170zRE(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZIZ = str;
        this.LIZJ = new C1900140zRB(applicationContext, str);
    }
}
