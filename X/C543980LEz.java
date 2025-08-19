package X;

import O.O;
import android.webkit.MimeTypeMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543980LEz {
    public int LIZ;
    public int LIZIZ;
    public long LIZJ;
    public final HashMap<Integer, Long> LIZLLL = new HashMap<>();

    public final void LIZ() {
        IDownloadService downloadService = DownloadServiceManager.INSTANCE.getDownloadService();
        Set<Integer> setKeySet = this.LIZLLL.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        downloadService.cancelAll(CollectionsKt___CollectionsKt.toList(setKeySet));
    }

    public final void LIZIZ(List<String> urls, final int i, final C0LF1 c0lf1) {
        String strC;
        Pair pair;
        String fileExtensionFromUrl;
        String str;
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.LIZJ = 0L;
        this.LIZIZ = 0;
        int i2 = 0;
        for (Object obj : urls) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final String str2 = (String) obj;
            IExternalService orNull = IExternalService.Companion.getOrNull();
            String str3 = null;
            if (orNull == null) {
                pair = null;
            } else {
                String strCacheDir = orNull.configService().cacheConfig().cacheDir();
                String strMd5Hex = DigestUtils.md5Hex(str2);
                Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
                try {
                    fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.med52", "gfipat", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (fileExtensionFromUrl != null && !StringsKt__StringsKt.isBlank(fileExtensionFromUrl)) {
                    strC = O.C(".", fileExtensionFromUrl);
                } else {
                    strC = ".mp4";
                }
                pair = TuplesKt.to(strCacheDir, O.C("download_", strMd5Hex, strC));
            }
            final int size = urls.size();
            final HashMap<Integer, Long> map = this.LIZLLL;
            if (pair != null) {
                str = (String) pair.getSecond();
                str3 = (String) pair.getFirst();
            } else {
                str = null;
            }
            DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
            AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(str2);
            absDownloadTaskWith.name(str);
            absDownloadTaskWith.savePath(str3);
            absDownloadTaskWith.monitorScene("op_download_media_parallel");
            absDownloadTaskWith.autoRemoveListener(true);
            absDownloadTaskWith.retryCount(downloadServiceManager.getRetryExpCount());
            absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0LF0
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    this.a.LIZIZ++;
                    C0LF1 c0lf12 = c0lf1;
                    if (c0lf12 != null) {
                        c0lf12.onCancel();
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    if (downloadInfo == null) {
                        return;
                    }
                    map.put(Integer.valueOf(downloadInfo.getId()), Long.valueOf(downloadInfo.getCurBytes()));
                    C543980LEz c543980LEz = this.a;
                    Collection<Long> collectionValues = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    c543980LEz.LIZJ = CollectionsKt___CollectionsKt.sumOfLong(collectionValues);
                    int i4 = (int) ((r5.LIZJ * 100) / i);
                    this.a.LIZ = i4;
                    if (i4 >= 0 && i4 <= 100) {
                        C0LF1 c0lf12 = c0lf1;
                        if (c0lf12 != null) {
                            c0lf12.onProgress(i4);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("progress error, curBytes=");
                    sb.append(downloadInfo.getCurBytes());
                    sb.append(",totalBytes=");
                    sb.append(downloadInfo.getTotalBytes());
                    sb.append(",progress=");
                    sb.append(this.a.LIZ);
                    ALog.i("OpenPlatform_SHARE_MediaDownloader", StringBuilderCache.release(sb));
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r9) {
                    /*
                        r8 = this;
                        java.lang.String r0 = "entity"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = r9.getSavePath()
                        if (r0 == 0) goto L54
                        X.0LEz r5 = r8.a
                        int r2 = r2
                        X.0LF1 r4 = r3
                        java.lang.String r3 = r4
                        int r1 = r5.LIZIZ
                        int r0 = r1 + 1
                        r5.LIZIZ = r0
                        r7 = 1
                        int r2 = r2 - r7
                        if (r1 != r2) goto L24
                        if (r4 == 0) goto L54
                        r0 = 100
                        r4.onProgress(r0)
                    L24:
                        r6 = 0
                        if (r4 == 0) goto L54
                        java.lang.String r5 = r9.getSavePath()
                        r2 = 0
                        if (r5 == 0) goto L5e
                        r1 = 2
                        java.lang.String r0 = "/"
                        boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r2, r1, r6)
                        if (r0 != r7) goto L5e
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = r9.getSavePath()
                        r1.append(r0)
                        java.lang.String r0 = r9.getName()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    L4d:
                        r4.onSuccess(r3, r0)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        if (r0 != 0) goto L5d
                    L54:
                        X.0LF1 r1 = r3
                        if (r1 == 0) goto L5d
                        java.lang.String r0 = "save path error"
                        r1.onError(r0)
                    L5d:
                        return
                    L5e:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = r9.getSavePath()
                        r1.append(r0)
                        java.lang.String r0 = java.io.File.separator
                        r1.append(r0)
                        java.lang.String r0 = r9.getName()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        goto L4d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0LF0.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    this.a.LIZIZ++;
                    C0LF1 c0lf12 = c0lf1;
                    if (c0lf12 != null) {
                        c0lf12.onError(String.valueOf(baseException));
                    }
                }
            });
            absDownloadTaskWith.download();
            i2 = i3;
        }
    }
}
