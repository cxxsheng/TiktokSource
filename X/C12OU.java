package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.appdownloader.notification.AppNotificationItem;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationType;
import java.text.DecimalFormat;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12OU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OU implements C12OM {
    public final LunaDownloadDelegate a;
    public boolean b;
    public boolean c;
    public final LunaNotificationType d;
    public final C12OX e;

    @Override // X.C12OM
    public final void dr(int i) {
    }

    @Override // X.C12OM
    public final LifecycleOwner getLifecycleOwner() {
        return null;
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        int status;
        C12OC.LJIIIIZZ("GlobalListener: onCanceled");
        this.a.LJ();
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        } else {
            status = 0;
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        int status;
        C12OC.LJIIIIZZ("GlobalListener: onFirstSuccess");
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        } else {
            status = 0;
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        int status;
        C12OC.LJIIIIZZ("GlobalListener: onPrepare");
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        } else {
            status = 0;
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        C12OC.LJIIIIZZ("GlobalListener: onFirstStart");
        C12OV c12ov = this.a.LJFF;
        c12ov.LJIIIZ = -1L;
        c12ov.LIZLLL = 0L;
        c12ov.LJ = 0L;
        int status = 0;
        c12ov.LJFF = 0;
        c12ov.LJI = -1;
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        int status;
        this.a.LJFF.LJFF++;
        C12OC.LJIIIIZZ("GlobalListener: onPause");
        this.a.LJFF.LJIIIZ = -1L;
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        } else {
            status = 0;
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            this.a.LJFF.LJII = downloadInfo.getDownloadProcess();
            this.a.LJFF.LJIIIIZZ = downloadInfo.getRealDownloadTime();
            Lazy lazy = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(Integer.valueOf(downloadInfo.getStatus()), "luna_download_info_status");
        }
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        int downloadProcess;
        C12OV c12ov = this.a.LJFF;
        int status = 0;
        if (c12ov.LJI < 0) {
            if (downloadInfo != null) {
                downloadProcess = downloadInfo.getDownloadProcess();
            } else {
                downloadProcess = 0;
            }
            c12ov.LJI = downloadProcess;
        }
        C12OC.LJIIIIZZ("GlobalListener: onStart");
        C12OV c12ov2 = this.a.LJFF;
        c12ov2.getClass();
        c12ov2.LJIIIZ = System.currentTimeMillis();
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        long realDownloadTime;
        String str;
        C12OC.LJIIIIZZ("GlobalListener: onSuccessed");
        C12OV c12ov = this.a.LJFF;
        c12ov.LIZ();
        long j = -1;
        c12ov.LJIIIZ = -1L;
        c12ov.LJII = 100;
        String str2 = C12P2.LIZ;
        DownloadInfo downloadInfoLIZLLL = C12P2.LIZLLL();
        if (downloadInfoLIZLLL != null) {
            realDownloadTime = downloadInfoLIZLLL.getRealDownloadTime();
        } else {
            realDownloadTime = -1;
        }
        c12ov.LJIIIIZZ = realDownloadTime;
        C2196311Aqo c2196311Aqo = this.a.LJFF.LIZ;
        if (c2196311Aqo != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
            long j2 = LunaDownloadUtils.LJII().LIZLLL + LunaDownloadUtils.LJII().LJ;
            if (j2 >= 0 && LunaDownloadUtils.LJII().LJ >= 0) {
                if (j2 > 0) {
                    str = new DecimalFormat("0.##").format(Float.valueOf((LunaDownloadUtils.LJII().LJ / j2) * 100));
                } else {
                    str = "0";
                }
            } else {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            int i = 100 - LunaDownloadUtils.LJII().LJI;
            if (j2 < 0) {
                j2 = -1;
            }
            eventMapBuilderNewBuilder.appendParam("download_duration", String.valueOf(j2));
            int i2 = LunaDownloadUtils.LJII().LJFF;
            if (i2 < 0) {
                i2 = -1;
            }
            eventMapBuilderNewBuilder.appendParam("download_pause_cnt", String.valueOf(i2));
            long j3 = LunaDownloadUtils.LJII().LJ;
            if (j3 < 0) {
                j3 = -1;
            }
            eventMapBuilderNewBuilder.appendParam("background_duration", String.valueOf(j3));
            long j4 = LunaDownloadUtils.LJII().LIZLLL;
            if (j4 >= 0) {
                j = j4;
            }
            eventMapBuilderNewBuilder.appendParam("foreground_duration", String.valueOf(j));
            eventMapBuilderNewBuilder.appendParam("background_pct", str);
            if (i < 0) {
                i = -1;
            }
            eventMapBuilderNewBuilder.appendParam("last_download_pct", String.valueOf(i));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDirectToLunaDownload", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;)V", "0");
        }
        int status = 0;
        if (downloadInfo != null) {
            boolean z = this.c;
            LunaNotificationType notificationType = this.d;
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            if (C19790512Om.LIZ().LJI()) {
                AbsNotificationItem notificationItem = DownloadNotificationManager.getInstance().getNotificationItem(downloadInfo.getId());
                if (notificationItem == null) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    int id = downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(downloadInfo.getTitle());
                    sb.append("·抖音音乐版");
                    notificationItem = new AppNotificationItem(applicationContext, id, StringBuilderCache.release(sb), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
                    DownloadNotificationManager.getInstance().addNotification(notificationItem);
                } else {
                    notificationItem.updateNotificationItem(downloadInfo);
                }
                notificationItem.setTotalBytes(downloadInfo.getTotalBytes());
                notificationItem.setCurBytes(downloadInfo.getTotalBytes());
                notificationItem.refreshStatus(downloadInfo.getStatus(), null, false, false);
                if (z) {
                    Lazy lazy = MusicKVUtils.LIZ;
                    MusicKVUtils.LJI(Integer.valueOf(((Number) MusicKVUtils.LIZLLL("luna_resume_install_notification_count", 0)).intValue() + 1), "luna_resume_install_notification_count");
                }
                LunaNotificationType lunaNotificationType = C12OJ.LIZ;
                C12OJ.LIZLLL = z;
                C12OJ.LIZ = notificationType;
                Lazy lazy2 = MusicKVUtils.LIZ;
                MusicKVUtils.LJI(Long.valueOf(System.currentTimeMillis()), "luna_install_notification_show_time");
                MusicKVUtils.LJI(Integer.valueOf(((Number) MusicKVUtils.LIZLLL("luna_install_notification_show_count", 0)).intValue() + 1), "luna_install_notification_show_count");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                C12OC.LJ(downloadInfo, eventMapBuilderNewBuilder2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_apk_install_notification_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logNotificationShowEvent", "(Lcom/ss/android/socialbase/downloader/model/DownloadInfo;)V", "0");
            }
            this.c = false;
        }
        if (this.b) {
            this.e.run();
        }
        this.b = true;
        Lazy lazy3 = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        int status;
        C12OC.LJIIIIZZ("GlobalListener: onRetry");
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        } else {
            status = 0;
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        int status;
        C12OC.LJIIIIZZ("GlobalListener: onRetryDelay");
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        } else {
            status = 0;
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        int status;
        this.a.LJFF.LJFF++;
        C12OC.LJIIIIZZ("GlobalListener: onFailed");
        this.a.LJFF.LJIIIZ = -1L;
        Lazy lazy = MusicKVUtils.LIZ;
        if (downloadInfo != null) {
            status = downloadInfo.getStatus();
        } else {
            status = 0;
        }
        MusicKVUtils.LJI(Integer.valueOf(status), "luna_download_info_status");
    }

    public C12OU(LunaDownloadDelegate downloadDelegate, boolean z, boolean z2, LunaNotificationType type) {
        Intrinsics.checkNotNullParameter(downloadDelegate, "downloadDelegate");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = downloadDelegate;
        this.b = z;
        this.c = z2;
        this.d = type;
        this.e = new C12OX(this);
    }
}
