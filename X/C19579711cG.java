package X;

import android.content.Context;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.util.AppInstallUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11cG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19579711cG implements DownloadStatusChangeListener {
    public Function0<Unit> a;
    public final AdDownloadModel b;
    public final Context c;
    public int d;
    public final int e;
    public boolean f;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        this.d = 0;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        this.d = 3;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        this.d = 5;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        String downloadUrl;
        String downloadUrl2;
        DownloadInfo appDownloadInfo;
        String downloadUrl3;
        this.d = 4;
        if (this.f) {
            Function0<Unit> function0 = this.a;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        TTDownloader tTDownloaderInst = TTDownloader.inst(this.c);
        AdDownloadModel adDownloadModel = this.b;
        Integer num = null;
        if (adDownloadModel != null) {
            downloadUrl = adDownloadModel.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        tTDownloaderInst.unbind(downloadUrl, this.e);
        AdDownloadModel adDownloadModel2 = this.b;
        Context context = this.c;
        Intrinsics.checkNotNullParameter(context, "context");
        if (adDownloadModel2 == null || (downloadUrl2 = adDownloadModel2.getDownloadUrl()) == null || (appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(context, downloadUrl2)) == null || appDownloadInfo.isAutoInstall()) {
            return;
        }
        AdDownloadModel adDownloadModel3 = this.b;
        if (adDownloadModel3 != null && (downloadUrl3 = adDownloadModel3.getDownloadUrl()) != null) {
            num = (Integer) ((LinkedHashMap) C961240b0p.LIZ).get(downloadUrl3);
        }
        int i = this.e;
        if (num == null || num.intValue() != i) {
            return;
        }
        AppInstallUtils.startInstall(appDownloadInfo);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        this.d = 1;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        this.d = 2;
    }

    public C19579711cG(Function0<Unit> function0, AdDownloadModel adDownloadModel, Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.a = function0;
        this.b = adDownloadModel;
        this.c = applicationContext;
        this.e = hashCode();
        this.f = true;
    }
}
