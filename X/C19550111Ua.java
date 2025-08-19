package X;

import android.content.Context;
import com.ss.android.download.api.ActionDecisionApi;
import com.ss.android.download.api.DownloadConfigure;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.config.IDownloadButtonClickListener;
import com.ss.android.download.api.config.OnItemClickListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.downloadad.api.AdDownloadCompletedEventHandler;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONObject;

/* renamed from: X.11Ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19550111Ua implements ITTDownloader {
    public static volatile C19550111Ua LIZIZ;
    public final TTDownloader LIZ;

    @Override // com.ss.android.download.api.ITTDownloader
    public final AdDownloadCompletedEventHandler getAdDownloadCompletedEventHandler() {
        return this.LIZ.getAdDownloadCompletedEventHandler();
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final AdWebViewDownloadManager getAdWebViewDownloadManager() {
        return this.LIZ.getAdWebViewDownloadManager();
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final DownloadConfigure getDownloadConfigure() {
        return this.LIZ.getDownloadConfigure();
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void addDownloadCompletedListener(DownloadCompletedListener downloadCompletedListener) {
        this.LIZ.addDownloadCompletedListener(downloadCompletedListener);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final DownloadInfo getDownloadInfo(String str) {
        return this.LIZ.getDownloadInfo(str);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final boolean isStarted(String str) {
        return this.LIZ.isStarted(str);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void removeDownloadCompletedListener(DownloadCompletedListener downloadCompletedListener) {
        this.LIZ.removeDownloadCompletedListener(downloadCompletedListener);
    }

    public C19550111Ua(Context context) {
        this.LIZ = TTDownloader.inst(context);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void cancel(String str) {
        this.LIZ.cancel(str);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void cancel(String str, boolean z) {
        this.LIZ.cancel(str, z);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void unbind(String str, int i) {
        this.LIZ.unbind(str, i);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final DownloadInfo getDownloadInfo(String str, String str2) {
        return this.LIZ.getDownloadInfo(str, str2);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void action(String str, long j, int i) {
        this.LIZ.action(str, j, i);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void action(String str, int i, DownloadEventConfig downloadEventConfig) {
        this.LIZ.action(str, i, downloadEventConfig);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void bind(int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        this.LIZ.bind(i, downloadStatusChangeListener, downloadModel);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void bind(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
        this.LIZ.bind(context, i, downloadStatusChangeListener, downloadModel);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final ActionDecisionApi getActionDecision(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        return this.LIZ.getActionDecision(str, j, i, downloadEventConfig, downloadController);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        this.LIZ.action(str, j, i, downloadEventConfig, downloadController);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, JSONObject jSONObject) {
        this.LIZ.action(str, j, i, downloadEventConfig, downloadController, jSONObject);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        this.LIZ.action(str, j, i, downloadEventConfig, downloadController, iDownloadButtonClickListener);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadModel downloadModel) {
        this.LIZ.action(str, j, i, downloadEventConfig, downloadController, downloadModel);
    }

    @Override // com.ss.android.download.api.ITTDownloader
    public final void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController, OnItemClickListener onItemClickListener, IDownloadButtonClickListener iDownloadButtonClickListener) {
        this.LIZ.action(str, j, i, downloadEventConfig, downloadController, onItemClickListener, iDownloadButtonClickListener);
    }
}
