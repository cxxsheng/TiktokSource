package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.feed.downloadorder.DownloadOrderServiceImpl;
import com.ss.android.ugc.aweme.commercialize.ab.AdOrderRecordServiceSettings;
import com.ss.android.ugc.aweme.commercialize.ordercenter.IDownloadOrderService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11b3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19572211b3 implements DownloadCompletedListener {
    public static volatile C19572211b3 LIZJ;
    public Map<String, Integer> LIZ;
    public volatile boolean LIZIZ;

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    public C19572211b3() {
        AppDownloadServiceDelegate.LJIIL().LJIIJ().addDownloadCompletedListener(this);
    }

    public final Map<String, Integer> LIZ() {
        if (this.LIZ == null) {
            this.LIZ = new ConcurrentHashMap();
        }
        return this.LIZ;
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        LIZ().remove(downloadInfo.getUrl());
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
        LIZ().remove(downloadInfo.getUrl());
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
        String logExtra;
        Integer num;
        IDownloadOrderService iDownloadOrderServiceLIZIZ;
        if (((C19572411b5) AdOrderRecordServiceSettings.LIZIZ.getValue()).LIZ()) {
            String packageName = downloadModel.getPackageName();
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (!TextUtils.isEmpty(packageName) && !TextUtils.equals(curUserId, "0")) {
                Long lValueOf = null;
                int iLJIIL = -1;
                if (downloadModel.isAd()) {
                    logExtra = downloadModel.getLogExtra();
                    if (!TextUtils.isEmpty(logExtra)) {
                        lValueOf = Long.valueOf(downloadModel.getId());
                        iLJIIL = CommonAdDataBaseUtils.LJIIL(logExtra);
                    }
                    num = 200101;
                } else if (downloadModel.getCallScene() == 3) {
                    num = 200102;
                    logExtra = null;
                } else {
                    logExtra = null;
                    num = null;
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDownloadOrderService.class, false);
                if (serviceFromMap != null) {
                    iDownloadOrderServiceLIZIZ = (IDownloadOrderService) serviceFromMap;
                } else {
                    iDownloadOrderServiceLIZIZ = DownloadOrderServiceImpl.LIZIZ();
                }
                iDownloadOrderServiceLIZIZ.LIZ(new C1567110qm2(iLJIIL, lValueOf, packageName, downloadModel.getDownloadUrl(), logExtra, num), true);
            }
        }
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
        int errorCode;
        boolean zOptBoolean;
        if (baseException != null && (errorCode = baseException.getErrorCode()) != 1012 && errorCode != 1013) {
            if (!LIZ().containsKey(downloadInfo.getUrl())) {
                LIZ().put(downloadInfo.getUrl(), 1);
            } else {
                LIZ().put(downloadInfo.getUrl(), Integer.valueOf(LIZ().get(downloadInfo.getUrl()).intValue() + 1));
            }
            if (!TextUtils.isEmpty(downloadInfo.getExtra())) {
                try {
                    zOptBoolean = new JSONObject(downloadInfo.getExtra()).optBoolean("download_silent");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.do.man.glo7", "cansdi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                zOptBoolean = false;
            }
            Integer num = LIZ().get(downloadInfo.getUrl());
            if (GlobalInfo.getDownloadSettings().optInt("is_enable_show_retry_download_dialog") == 1 && num != null && num.intValue() <= 1 && !this.LIZIZ && NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && !zOptBoolean) {
                Worker.postMain(new RunnableC19572311b4(this, downloadInfo));
            }
        }
    }
}
