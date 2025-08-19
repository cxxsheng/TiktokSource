package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileListener;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.11bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19577811bx implements BdpDownloadFileService {
    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService
    public final void cancelDownload(int i) {
        Downloader.getInstance(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()).cancel(i, true);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileService
    public final int downloadFile(final BdpDownloadFileTask bdpDownloadFileTask, final BdpDownloadFileListener bdpDownloadFileListener) {
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.11dK
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                bdpDownloadFileListener.onDownloadCanceled(bdpDownloadFileTask);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                bdpDownloadFileListener.onDownloadPaused(bdpDownloadFileTask);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                bdpDownloadFileListener.onDownloadPrepared(bdpDownloadFileTask);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                bdpDownloadFileListener.onDownloadStart(bdpDownloadFileTask);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
                bdpDownloadFileListener.onDownloadActions("first_start", bdpDownloadFileTask, downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
                bdpDownloadFileListener.onDownloadActions("first_success", bdpDownloadFileTask, downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                bdpDownloadFileListener.onDownloadProgress(bdpDownloadFileTask, downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                bdpDownloadFileTask.setDownloadFilePath(downloadInfo.getTargetFilePath());
                bdpDownloadFileListener.onDownloadSuccess(bdpDownloadFileTask);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                bdpDownloadFileListener.onDownloadFailed(bdpDownloadFileTask, baseException.getErrorMessage(), baseException);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener
            public final void onReceiveRequestLog(DownloadInfo downloadInfo, String str) {
                bdpDownloadFileListener.onReceiveRequestLog(str, downloadInfo.getContentEncoding());
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                bdpDownloadFileListener.onDownloadActions("retry", bdpDownloadFileTask, downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                bdpDownloadFileListener.onDownloadActions("retry_delay", bdpDownloadFileTask, downloadInfo);
            }
        };
        DownloadTask downloadTaskWith = BaseDownloader.with(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        downloadTaskWith.url(bdpDownloadFileTask.getUrl());
        downloadTaskWith.md5(bdpDownloadFileTask.getMd5());
        downloadTaskWith.savePath(bdpDownloadFileTask.getSaveDir());
        downloadTaskWith.name(bdpDownloadFileTask.getTargetFileName());
        downloadTaskWith.force(bdpDownloadFileTask.isForce());
        downloadTaskWith.handleRequest();
        downloadTaskWith.fastDownload();
        if (bdpDownloadFileTask.getBackupUrls() != null) {
            downloadTaskWith.backUpUrls(bdpDownloadFileTask.getBackupUrls());
            downloadTaskWith.backUpUrlRetryCount(1);
        }
        if (bdpDownloadFileTask.getExtraHeaders() != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : bdpDownloadFileTask.getExtraHeaders().entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    if (value == null) {
                        value = "";
                    }
                    arrayList.add(new HttpHeader(key, value));
                }
                downloadTaskWith.extraHeaders(arrayList);
            }
        }
        downloadTaskWith.addDownloadListener(absDownloadListener.hashCode(), absDownloadListener, ListenerType.SUB, true);
        int iDownload = downloadTaskWith.download();
        bdpDownloadFileTask.setId(iDownload);
        return iDownload;
    }
}
