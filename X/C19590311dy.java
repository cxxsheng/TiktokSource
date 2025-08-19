package X;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.diff.core.exception.PatchException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultUpdateFlavorService;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.UpdateTokenCertHelper;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogDiffCacheOptExp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19590311dy {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ C19589611dr LIZIZ;
    public final /* synthetic */ DownloadInfo LIZJ;

    public final void LIZ(final Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patch failed:");
        sb.append(throwable.getMessage());
        UpdateLogKt.LIZIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        UpdateManager updateManager = UpdateManager.LIZ;
        C19589611dr c19589611dr = this.LIZIZ;
        String str = c19589611dr.n;
        int i = c19589611dr.h;
        updateManager.getClass();
        UpdateManager.LJIJ(i, jCurrentTimeMillis, str, false);
        this.LIZIZ.LIZIZ("patch_fail");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiffUpdateDownloader$onSuccessed$1$1_onFailed");
        final C19589611dr c19589611dr2 = this.LIZIZ;
        final DownloadInfo downloadInfo = this.LIZJ;
        transmitHandler.post(new Runnable() { // from class: X.11dz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int errorCode;
                C19589611dr c19589611dr3 = c19589611dr2;
                DownloadInfo downloadInfo2 = downloadInfo;
                C19589611dr c19589611dr4 = c19589611dr2;
                Throwable throwable2 = throwable;
                c19589611dr4.getClass();
                Intrinsics.checkNotNullParameter(throwable2, "throwable");
                if (throwable2 instanceof PatchException) {
                    errorCode = ((PatchException) throwable2).getErrorCode();
                } else {
                    errorCode = 0;
                }
                c19589611dr3.onFailed(downloadInfo2, new BaseException(errorCode, throwable));
            }
        });
    }

    public final void LIZIZ(C19773312Hw diffFile) {
        Intrinsics.checkNotNullParameter(diffFile, "diffFile");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        UpdateManager updateManager = UpdateManager.LIZ;
        C19589611dr c19589611dr = this.LIZIZ;
        String str = c19589611dr.n;
        int i = c19589611dr.h;
        updateManager.getClass();
        UpdateManager.LJIJ(i, jCurrentTimeMillis, str, true);
        if (((Boolean) UpdateDialogDiffCacheOptExp.LIZ.getValue()).booleanValue()) {
            this.LIZIZ.LIZIZ("patch_success");
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiffUpdateDownloader$onSuccessed$1$1_onSuccess");
        final C19589611dr c19589611dr2 = this.LIZIZ;
        final DownloadInfo downloadInfo = this.LIZJ;
        transmitHandler.post(new Runnable() { // from class: X.11d8
            public CallbackRunnable _d_p;

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x017b -> B:36:0x009e). Please report as a decompilation issue!!! */
            @Override // java.lang.Runnable
            public final void run() {
                NotificationCompat.Builder builder;
                C19589611dr c19589611dr3 = c19589611dr2;
                DownloadInfo downloadInfo2 = downloadInfo;
                c19589611dr3.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c19589611dr3.b);
                sb.append('/');
                sb.append(c19589611dr3.d);
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    UpdateLogKt.LIZIZ("onPatchSuccess installApk is not exist");
                    IDownloadListener iDownloadListener = c19589611dr3.k;
                    if (iDownloadListener != null) {
                        iDownloadListener.onFailed(downloadInfo2, new BaseException(-2, new IOException()));
                    }
                    c19589611dr3.p = null;
                    return;
                }
                UpdateManager updateManager2 = UpdateManager.LIZ;
                int i2 = c19589611dr3.f;
                int i3 = c19589611dr3.g;
                updateManager2.getClass();
                UpdateManager.LJFF = i2;
                Lazy lazy = UpdateManager.LIZIZ;
                ((Keva) lazy.getValue()).storeInt("download_version", i2);
                UpdateManager.LJI = i3;
                ((Keva) lazy.getValue()).storeInt("package_type", i3);
                C19580911cS c19580911cS = c19589611dr3.p;
                if (c19580911cS != null) {
                    c19580911cS.cancel();
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    Context applicationContext = appContextManager.getApplicationContext();
                    Object systemService = applicationContext.getSystemService("notification");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                    NotificationManager notificationManager = (NotificationManager) systemService;
                    String notificationChannelId = AppDownloader.getInstance().getNotificationChannelId();
                    if (Build.VERSION.SDK_INT < 26) {
                        builder = new NotificationCompat.Builder(appContextManager.getApplicationContext(), "update_notification");
                    } else {
                        if (notificationChannelId == null || notificationChannelId.length() == 0) {
                            notificationChannelId = AppDownloadUtils.getNotificationChannelId(appContextManager.getApplicationContext());
                        }
                        try {
                            if (AppDownloader.getInstance().getAppDownloadNotificationBuilder() != null) {
                                builder = AppDownloader.getInstance().getAppDownloadNotificationBuilder().createNotification(appContextManager.getApplicationContext(), notificationChannelId);
                            } else {
                                builder = new NotificationCompat.Builder(appContextManager.getApplicationContext(), notificationChannelId);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.awe45", "senot2canins2", "java/lang/Exception", ProfileManager.VERSION);
                            builder = new NotificationCompat.Builder(AppContextManager.INSTANCE.getApplicationContext(), "update_notification");
                        }
                    }
                    builder.setWhen(c19580911cS.getFirstShowTime());
                    Intent intent = new Intent("android.intent.action.VIEW");
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    intent.setDataAndType(C0I88.LIZ(appContextManager2.getApplicationContext(), file), "application/vnd.android.package-archive");
                    PendingIntent pendingIntentLIZIZ = C19580911cS.LIZIZ(applicationContext, 0, intent, 0, false);
                    DefaultUpdateFlavorService.LIZLLL().LIZIZ();
                    builder.setSmallIcon(R.drawable.__res_0x7f080184);
                    builder.setTicker(applicationContext.getString(R.string.__res_0x7f118582, appContextManager2.getAppName(), c19580911cS.LIZ));
                    builder.setContentTitle(appContextManager2.getStringAppName());
                    builder.setContentText(applicationContext.getString(R.string.__res_0x7f118581, c19580911cS.LIZ));
                    builder.setContentIntent(pendingIntentLIZIZ);
                    builder.setAutoCancel(true);
                    builder.setOngoing(false);
                    Notification notificationBuild = builder.build();
                    notificationBuild.flags |= 2;
                    if (Build.VERSION.SDK_INT < 24 || notificationManager.areNotificationsEnabled()) {
                        notificationManager.notify(R.id.yws, notificationBuild);
                    }
                }
                c19589611dr3.p = null;
                UpdateLogKt.LIZIZ("onPatchSuccess auto install");
                if (!c19589611dr3.l) {
                    UpdateTokenCertHelper updateTokenCertHelper = UpdateTokenCertHelper.LIZ;
                    Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                    int i4 = c19589611dr3.f;
                    updateTokenCertHelper.getClass();
                    UpdateTokenCertHelper.LIZIZ(applicationContext2, file, i4, false);
                }
                IDownloadListener iDownloadListener2 = c19589611dr3.k;
                if (iDownloadListener2 == null) {
                    return;
                }
                iDownloadListener2.onSuccessed(downloadInfo2);
            }
        });
    }

    public C19590311dy(long j, C19589611dr c19589611dr, DownloadInfo downloadInfo) {
        this.LIZ = j;
        this.LIZIZ = c19589611dr;
        this.LIZJ = downloadInfo;
    }
}
