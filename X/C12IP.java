package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12IP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IP implements InterfaceC1830906zY {
    public final Map<String, DownloadTask> LIZ = new LinkedHashMap();
    public final Map<String, DownloadTask> LIZIZ = new LinkedHashMap();

    @Override // X.InterfaceC1830906zY
    public final boolean LIZIZ() {
        return this.LIZIZ.isEmpty();
    }

    public static Downloader LIZJ() {
        Downloader downloader = Downloader.getInstance(C1621630sBy.LJI());
        Intrinsics.checkNotNullExpressionValue(downloader, "getInstance(...)");
        return downloader;
    }

    @Override // X.InterfaceC1830906zY
    public final void LIZ(String url, String dir, final String filename, final C1830206zR callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DownloadTask downloadTaskWith = (DownloadTask) ((LinkedHashMap) this.LIZIZ).get(filename);
        if (downloadTaskWith == null) {
            downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
            downloadTaskWith.url(url);
            downloadTaskWith.name(filename);
            downloadTaskWith.savePath(dir);
            downloadTaskWith.monitorScene("live_replay_thumb");
            downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.12IQ
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPause(DownloadInfo downloadInfo) {
                    super.onPause(downloadInfo);
                    callback.onPause();
                    DownloadTask downloadTask = (DownloadTask) ((LinkedHashMap) this.LIZ).get(filename);
                    if (downloadTask != null) {
                        this.getClass();
                        C12IP.LIZJ().removeSubThreadListener(downloadTask.getDownloadId(), this);
                    }
                    this.LIZ.remove(filename);
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    super.onProgress(downloadInfo);
                    if (downloadInfo != null) {
                        C12IR c12ir = callback;
                        String str = filename;
                        downloadInfo.getTotalBytes();
                        downloadInfo.getCurBytes();
                        downloadInfo.getDownloadProcess();
                        c12ir.LIZ();
                        if (downloadInfo.getDownloadProcess() % 10 == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("beginOrResumeDownload for: ");
                            sb.append(str);
                            sb.append(", progress = ");
                            sb.append(downloadInfo.getDownloadProcess());
                            ALogger.d("ThumbProcessDownloadHelper", StringBuilderCache.release(sb));
                        }
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    C12IR c12ir = callback;
                    MapsKt__MapsKt.emptyMap();
                    c12ir.onSuccess();
                    DownloadTask downloadTask = (DownloadTask) ((LinkedHashMap) this.LIZ).get(filename);
                    if (downloadTask != null) {
                        this.getClass();
                        C12IP.LIZJ().removeSubThreadListener(downloadTask.getDownloadId(), this);
                    }
                    this.LIZ.remove(filename);
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onFailed(downloadInfo, e);
                    C12IR c12ir = callback;
                    e.getErrorCode();
                    MapsKt__MapsKt.emptyMap();
                    c12ir.onFail();
                    DownloadTask downloadTask = (DownloadTask) ((LinkedHashMap) this.LIZ).get(filename);
                    if (downloadTask != null) {
                        this.getClass();
                        C12IP.LIZJ().removeSubThreadListener(downloadTask.getDownloadId(), this);
                    }
                    this.LIZ.remove(filename);
                }
            });
            downloadTaskWith.download();
        } else {
            LIZJ().resume(downloadTaskWith.getDownloadId());
        }
        this.LIZ.put(filename, downloadTaskWith);
    }
}
