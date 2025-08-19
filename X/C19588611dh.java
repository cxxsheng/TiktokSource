package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feedback.service.RuntimeBehaviorServiceImpl;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.11dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19588611dh {
    public static final Map<String, Integer> LIZLLL = Collections.synchronizedMap(new HashMap());
    public int LIZ = -1;
    public AbsDownloadListener LIZIZ;
    public boolean LIZJ;

    public final void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DownloadServiceManager.INSTANCE.getDownloadService().getPageLifeMonitor(this.LIZ).getClass();
    }

    public final void LIZJ(Context context, String url, String name, String savePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(url);
        absDownloadTaskWith.name(name);
        absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("downloader_scene", UGCMonitor.TYPE_VIDEO));
        absDownloadTaskWith.savePath(savePath);
        absDownloadTaskWith.mainThreadListener(this.LIZIZ);
        absDownloadTaskWith.autoRemoveListener(true);
        absDownloadTaskWith.monitorScene("feed_video");
        this.LIZ = absDownloadTaskWith.download();
    }

    public final void LIZIZ(final Context context, String sourceId, final String url, final String name, final String savePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        LocalVideoPlayerManager localVideoPlayerManagerLIZLLL = LocalVideoPlayerManager.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(savePath);
        sb.append(name);
        if (!localVideoPlayerManagerLIZLLL.LJIIJJI(sourceId, StringBuilderCache.release(sb), new C1FMJ() { // from class: X.11dY
            @Override // X.C1FMJ
            public final void onFailed() {
                this.LIZ.LIZJ(context, url, name, savePath);
            }

            @Override // X.C1FMJ
            public final void onSuccess(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("使用本地视频文件:");
                    sb2.append(filePath);
                    sb2.append(", 文件大小:");
                    sb2.append(new File(filePath).length());
                    ALog.e("ugc_aweme_downloadPath", StringBuilderCache.release(sb2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.loc1.DownloaderVideoWrapper$downloadShortVideo$isLocalAvailable$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                }
                File file = new File(filePath);
                RuntimeBehaviorServiceImpl.LIZ().event("download_success");
                DownloadInfo downloadInfo = new DownloadInfo();
                DownloadInfo.Builder builder = new DownloadInfo.Builder();
                downloadInfo.setCurBytes(file.length());
                downloadInfo.setTotalBytes(file.length());
                AbsDownloadListener absDownloadListener = this.LIZ.LIZIZ;
                if (absDownloadListener != null) {
                    absDownloadListener.onProgress(downloadInfo);
                }
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(filePath, separator, (String) null, 2, (Object) null);
                String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(filePath, separator, (String) null, 2, (Object) null);
                AbsDownloadListener absDownloadListener2 = this.LIZ.LIZIZ;
                if (absDownloadListener2 != null) {
                    builder.name(strSubstringAfterLast$default);
                    builder.savePath(strSubstringBeforeLast$default);
                    absDownloadListener2.onSuccessed(builder.build());
                }
            }
        })) {
            LIZJ(context, url, name, savePath);
        }
    }

    public final void LIZ(Context context, String sourceId, String originalUrl, String url, String fileSaveDirectory, String fileName) {
        DownloadInfo downloadInfo;
        AbsDownloadListener absDownloadListener;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileSaveDirectory, "fileSaveDirectory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Map<String, Integer> map = LIZLLL;
        Integer num = map.get(originalUrl);
        if (num != null) {
            num.intValue();
            if (Downloader.getInstance(context).canResume(num.intValue())) {
                int iIntValue = num.intValue();
                if (this.LIZIZ != null && (downloadInfo = Downloader.getInstance(context).getDownloadInfo(iIntValue)) != null && (absDownloadListener = this.LIZIZ) != null) {
                    absDownloadListener.onProgress(downloadInfo);
                }
                Downloader.getInstance(context).resume(num.intValue());
                Downloader.getInstance(context).addMainThreadListener(num.intValue(), this.LIZIZ);
                this.LIZ = num.intValue();
                this.LIZJ = true;
                return;
            }
        }
        DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
        AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(url);
        absDownloadTaskWith.name(fileName);
        absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("downloader_scene", UGCMonitor.TYPE_VIDEO));
        absDownloadTaskWith.savePath(fileSaveDirectory);
        absDownloadTaskWith.retryCount(downloadServiceManager.getRetryExpCount());
        absDownloadTaskWith.monitorScene("feed_video_long");
        absDownloadTaskWith.mainThreadListener(this.LIZIZ);
        int iDownload = absDownloadTaskWith.download();
        map.put(originalUrl, Integer.valueOf(iDownload));
        this.LIZ = iDownload;
        this.LIZJ = false;
    }
}
