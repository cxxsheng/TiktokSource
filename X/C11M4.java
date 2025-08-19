package X;

import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListener2;
import com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11M4, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11M4 implements DownloadStatusChangeListener2, DownloadStatusChangeListenerForInstall, DownloadStatusChangeListener {
    public final AdDownloadModel a;
    public DownloadInfo b;
    public final InterfaceC19528811Lv c;
    public final JSONObject d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ C11N1 g;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        int versionCode;
        if (GameCenterBase.LJIIIIZZ().LJII().optInt("version_update", 0) != 0 && (versionCode = this.a.getVersionCode()) > 0) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.g.LJI.getPackageManager(), this.a.getPackageName(), 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    if (versionCode > packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                        InterfaceC19528811Lv interfaceC19528811Lv = this.c;
                        if (interfaceC19528811Lv != null) {
                            interfaceC19528811Lv.onUpdate();
                            return;
                        }
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gap6", "chu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        InterfaceC19528811Lv interfaceC19528811Lv2 = this.c;
        if (interfaceC19528811Lv2 != null) {
            interfaceC19528811Lv2.onIdle();
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        InterfaceC19528811Lv interfaceC19528811Lv = this.c;
        if (interfaceC19528811Lv != null) {
            interfaceC19528811Lv.onInstalled(downloadShortInfo);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        InterfaceC19528811Lv interfaceC19528811Lv;
        if (!DownloadStatus.isDownloading(downloadShortInfo.status) && (interfaceC19528811Lv = this.c) != null) {
            interfaceC19528811Lv.onDownloadFailed(downloadShortInfo);
        }
    }

    public final void LIZIZ(String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_latest_download_time", 0);
        String strOptString = this.d.optString("biz_type", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("#");
        sb.append(strOptString);
        sharedPreferences.edit().putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).apply();
    }

    public final boolean LIZ(DownloadShortInfo downloadShortInfo) {
        int i;
        DownloadInfo downloadInfo;
        C11N1 c11n1 = this.g;
        if (!c11n1.LJIIIIZZ) {
            return true;
        }
        if (this.b == null && downloadShortInfo != null && (i = (int) downloadShortInfo.id) != 0 && (downloadInfo = Downloader.getInstance(c11n1.LJI).getDownloadInfo(i)) != null && TextUtils.equals(downloadInfo.getUrl(), this.a.getDownloadUrl())) {
            this.b = downloadInfo;
            return true;
        }
        if (this.b == null) {
            return false;
        }
        if (downloadShortInfo == null || r0.getId() == downloadShortInfo.id) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        if (!LIZ(downloadShortInfo)) {
            return;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_latest_finish_time", 0);
        String strOptString = this.d.optString("biz_type", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getDownloadUrl());
        sb.append("#");
        sb.append(strOptString);
        sharedPreferences.edit().putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).apply();
        InterfaceC19528811Lv interfaceC19528811Lv = this.c;
        if (interfaceC19528811Lv != null) {
            interfaceC19528811Lv.onDownloadFinished(downloadShortInfo);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener2
    public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
        int id;
        DownloadInfo downloadInfo2;
        if (this.g.LJIIIIZZ) {
            if (this.b == null && downloadInfo != null && (id = downloadInfo.getId()) != 0 && (downloadInfo2 = Downloader.getInstance(this.g.LJI).getDownloadInfo(id)) != null && TextUtils.equals(downloadInfo2.getUrl(), this.a.getDownloadUrl())) {
                this.b = downloadInfo2;
            } else {
                DownloadInfo downloadInfo3 = this.b;
                if (downloadInfo3 != null) {
                    if (downloadInfo != null && downloadInfo3.getId() != downloadInfo.getId()) {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        if (this.g.LJII) {
            InterfaceC19528811Lv interfaceC19528811Lv = this.c;
            if (interfaceC19528811Lv != null) {
                interfaceC19528811Lv.k(downloadInfo);
                return;
            }
            return;
        }
        InterfaceC19528811Lv interfaceC19528811Lv2 = this.c;
        if (interfaceC19528811Lv2 == null) {
            return;
        }
        interfaceC19528811Lv2.onWaitingDownloadCompleteHandler(downloadInfo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall
    public final void onInstallFailed(DownloadShortInfo downloadShortInfo, int i) {
        InterfaceC19528811Lv interfaceC19528811Lv = this.c;
        if (interfaceC19528811Lv != null) {
            interfaceC19528811Lv.onInstallFailed(downloadShortInfo, i);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall
    public final void onJumpInstall(DownloadShortInfo downloadShortInfo, int i) {
        InterfaceC19528811Lv interfaceC19528811Lv = this.c;
        if (interfaceC19528811Lv != null) {
            interfaceC19528811Lv.onJumpInstall(downloadShortInfo, i);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        if (!LIZ(downloadShortInfo)) {
            return;
        }
        if (this.f) {
            LIZIZ(this.a.getDownloadUrl());
            this.f = false;
        }
        InterfaceC19528811Lv interfaceC19528811Lv = this.c;
        if (interfaceC19528811Lv != null) {
            interfaceC19528811Lv.onDownloadActive(downloadShortInfo, i);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        InterfaceC19528811Lv interfaceC19528811Lv;
        if (!LIZ(downloadShortInfo)) {
            return;
        }
        this.f = true;
        if (!this.e && (interfaceC19528811Lv = this.c) != null) {
            interfaceC19528811Lv.onDownloadPaused(downloadShortInfo, i);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(final DownloadModel downloadModel, DownloadController downloadController) {
        this.e = false;
        this.f = false;
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11L0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                try {
                    if (!TextUtils.isEmpty(downloadModel.getDownloadUrl()) && this.b.g.LJI != null) {
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("raw_data", this.b.d);
                        jSONObject.putOpt("time_stamp", Long.valueOf(System.currentTimeMillis()));
                        sharedPreferences.edit().putString(C0HJ7.LIZ(downloadModel.getDownloadUrl()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
                        sharedPreferences.getAll();
                        KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_info_key_url", 0).edit().putString(C0HJ7.LIZ(downloadModel.getDownloadUrl()), downloadModel.getDownloadUrl()).apply();
                        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_group_info", 0);
                        String strOptString = this.b.d.optString("task_group", "");
                        sharedPreferences2.edit().putString(downloadModel.getDownloadUrl(), strOptString).apply();
                        KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_use_new_downloader", 0).edit().putInt(downloadModel.getDownloadUrl(), 0).apply();
                        this.b.LIZIZ(downloadModel.getDownloadUrl());
                        if (downloadModel.getDownloadSettings() == null || downloadModel.getDownloadSettings().optInt("download_start_not_resubscribe", 0) == 0) {
                            this.b.g.LJFF(strOptString, downloadModel.getDownloadUrl(), true);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.GAppDownloadController$DownloadStatusChangeListenerImpl$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        InterfaceC19528811Lv interfaceC19528811Lv = this.c;
        if (interfaceC19528811Lv != null) {
            interfaceC19528811Lv.onDownloadStart(downloadModel, downloadController);
        }
    }

    public C11M4(C11N1 c11n1, AdDownloadModel adDownloadModel, InterfaceC19528811Lv interfaceC19528811Lv, JSONObject jSONObject, boolean z) {
        this.g = c11n1;
        this.a = adDownloadModel;
        DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(c11n1.LJI, adDownloadModel.getDownloadUrl());
        if (appDownloadInfo != null) {
            adDownloadModel.setNeedWifi(appDownloadInfo.isOnlyWifi());
        }
        this.c = interfaceC19528811Lv;
        this.d = jSONObject;
        this.e = z;
    }
}
