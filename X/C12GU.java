package X;

import android.content.Context;
import com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONObject;

/* renamed from: X.12GU, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12GU implements ITTDownloaderDepend {
    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final JSONObject getDownloadModelInfo() {
        Context applicationContext;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            applicationContext = iAppContextDepend.getApplicationContext();
        } else {
            applicationContext = null;
        }
        TTDownloader tTDownloaderInst = TTDownloader.inst(applicationContext);
        if (tTDownloaderInst == null) {
            return null;
        }
        return tTDownloaderInst.getDownloadModelInfo();
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final boolean isDownloaded(Context context, String str) {
        DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(context, str);
        if (appDownloadInfo == null || !appDownloadInfo.isDownloaded()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final void unbind(Context context, String str, int i) {
        TTDownloader.inst(context).unbind(str, i);
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public void bind(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        TTDownloader.inst(context).bind(i, downloadStatusChangeListener, downloadModel);
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final void action(Context context, String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        TTDownloader.inst(context).action(str, j, i, downloadEventConfig, downloadController);
    }
}
