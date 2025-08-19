package X;

import Y.AContinuationS315S0200000_35;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.ContextCompat;
import bolts.Task;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.depend.INotificationClickCallback;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19578011bz extends AbstractC19578111c0 {
    public final AppTaskBuilder LJJJJZ;

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final int download() {
        return download(DownloadScene.DEFAULT);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final int download(DownloadScene scene) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJJIIJZLJL = scene;
        AppTaskBuilder appTaskBuilder = this.LJJJJZ;
        appTaskBuilder.name(this.LIZJ);
        appTaskBuilder.saveName(this.LJJJIL);
        appTaskBuilder.backUpUrls(this.LJIILIIL);
        appTaskBuilder.savePath(this.LJFF);
        appTaskBuilder.depend(this.LJJII);
        appTaskBuilder.retryCount(this.LJIIJ);
        appTaskBuilder.backUpUrlRetryCount(this.LJJIJIIJIL);
        appTaskBuilder.showNotification(this.LJIILJJIL);
        appTaskBuilder.extra(this.LJII);
        appTaskBuilder.mimeType(this.LJIILL);
        appTaskBuilder.force(this.LJJIJIL);
        appTaskBuilder.needReuseFirstConnection(this.LJJJJJL);
        appTaskBuilder.autoInstallWithNotification(this.LJJJJIZL);
        appTaskBuilder.notificationItem(this.LJJJJJ);
        appTaskBuilder.appDownloadEventListener(this.LJJJJI);
        appTaskBuilder.downloadSetting(this.LJJJJ);
        appTaskBuilder.needDefaultHttpServiceBackUp(true);
        appTaskBuilder.mainThreadListener(this.mainThreadListener);
        appTaskBuilder.subThreadListener(this.LJJI);
        appTaskBuilder.notificationListener(this.LJJIFFI);
        appTaskBuilder.autoResumed(this.LJIL);
        appTaskBuilder.headConnectionAvailable(this.LJJJJL);
        appTaskBuilder.showNotificationForAutoResumed(this.LJJ);
        appTaskBuilder.needHttpsToHttpRetry(this.LJIILLIIL);
        appTaskBuilder.packageName(this.LJIIZILJ);
        appTaskBuilder.md5(this.LJIJ);
        appTaskBuilder.fileUriProvider(null);
        appTaskBuilder.expectFileLength(0L);
        appTaskBuilder.retryDelayTimeCalculator(null);
        appTaskBuilder.iconUrl(this.LJIJI);
        appTaskBuilder.needSDKMonitor(this.LJIJJ);
        appTaskBuilder.monitorScene(this.LJIJJLI);
        appTaskBuilder.taskPriority(this.LJJIJLIJ);
        appTaskBuilder.setCacheLifeTimeMax(this.LJIIJJI);
        appTaskBuilder.ignoreInterceptor(this.LJJIIJ);
        appTaskBuilder.notificationClickCallback(this.LJJJJLL);
        appTaskBuilder.installBizType(this.LJJIZ);
        appTaskBuilder.installCertId(this.LJJJ);
        appTaskBuilder.installBizParamsJson(null);
        AppTaskBuilder appTaskBuilder2 = this.LJJJJZ;
        if (this.LJJJJLI) {
            appTaskBuilder2.handleRequest();
        }
        AppTaskBuilder appTaskBuilder3 = this.LJJJJZ;
        int i = C19578311c2.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (this.LJJIL) {
                    appTaskBuilder3.notificationClickCallback(new INotificationClickCallback() { // from class: X.11c3
                        @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                        public final boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
                            return false;
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                        public final boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
                            return false;
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                        public final boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) {
                            return true;
                        }
                    });
                }
            } else {
                INotificationClickCallback iNotificationClickCallback = new INotificationClickCallback() { // from class: X.0wl8
                    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                    public final boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
                        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                        return false;
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                    public final boolean onClickWhenUnSuccess(DownloadInfo downloadInfo) {
                        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                        return true;
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
                    public final boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
                        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                        Task.delay(500L).continueWith(new AContinuationS315S0200000_35(this.a, downloadInfo, 0), Task.UI_THREAD_EXECUTOR);
                        return false;
                    }
                };
                appTaskBuilder3.showNotification(true);
                appTaskBuilder3.notificationClickCallback(iNotificationClickCallback);
            }
        } else {
            AppDownloader.getInstance().setAppDownloadEventHandler(this.LJJJI);
        }
        final AppTaskBuilder appTaskBuilder4 = this.LJJJJZ;
        int i2 = this.LIZ.getApplicationInfo().targetSdkVersion;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 29 || (i2 != 29 ? i2 <= 29 : Environment.isExternalStorageLegacy())) {
            z = false;
        } else {
            z = true;
        }
        if (this.LJJIII && !z) {
            Context context = this.LIZ;
            C0HUR c0hur = new C0HUR() { // from class: X.11c1
                @Override // X.C0HUR
                public final void onDenied() {
                }

                @Override // X.C0HUR
                public final void onGranted() {
                    AppDownloader.getInstance().addDownloadTask(appTaskBuilder4);
                    C19578811c7 c19578811c7LIZ = C19578811c7.LIZ();
                    C19578011bz c19578011bz = this;
                    if (c19578011bz != null) {
                        c19578811c7LIZ.LIZ.put(c19578011bz.LIZIZ, c19578011bz);
                    } else {
                        c19578811c7LIZ.getClass();
                    }
                }
            };
            if (i3 >= 33 || (context != null && ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
                c0hur.onGranted();
            } else {
                C0HUO.LIZ(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, c0hur);
            }
        } else {
            C19578811c7.LIZ().LIZ.put(this.LIZIZ, this);
            AppDownloader.getInstance().addDownloadTask(appTaskBuilder4);
        }
        int downloadId = Downloader.getInstance(this.LIZ).getDownloadId(this.LJ, this.LJFF);
        this.LIZIZ = downloadId;
        return downloadId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19578011bz(Context context, String url, Object obj) {
        super(context, url);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LJJJJZ = new AppTaskBuilder(context, url, obj);
    }
}
