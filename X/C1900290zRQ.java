package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zRQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900290zRQ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String musicPath) {
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        String strLIZJ = RhythmMusicUtil.LIZJ(musicPath);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getImageBeatFilePath(...)");
        return strLIZJ;
    }

    public static void LIZ(Context context, final String str, final String str2, final AbsDownloadListener absDownloadListener) {
        if (context != null && str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            if (FileUtils.LIZJ(str2)) {
                absDownloadListener.onSuccessed(new DownloadInfo());
                return;
            }
            File file = new File(str2);
            DownloadTask downloadTaskWith = BaseDownloader.with(context);
            downloadTaskWith.url(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getParent());
            sb.append(File.separator);
            downloadTaskWith.savePath(StringBuilderCache.release(sb));
            downloadTaskWith.name(file.getName());
            downloadTaskWith.monitorScene("image_beat_file");
            downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0zRP
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                    super.onStart(downloadInfo);
                    C1370670lfC tag = C1370670lfC.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[BeatDownload] ImagesBeatDownloadHelper:downloadBeat onStart imageBeatUrl: ");
                    sb2.append(str);
                    sb2.append(", imageBeatPath: ");
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    int i = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    IDownloadListener iDownloadListener = absDownloadListener;
                    if (iDownloadListener != null) {
                        iDownloadListener.onSuccessed(downloadInfo);
                    }
                    C1370670lfC tag = C1370670lfC.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[BeatDownload] ImagesBeatDownloadHelper:downloadBeat onSucceed imageBeatUrl: ");
                    sb2.append(str);
                    sb2.append(", imageBeatPath: ");
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    int i = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    String message;
                    super.onFailed(downloadInfo, baseException);
                    IDownloadListener iDownloadListener = absDownloadListener;
                    if (iDownloadListener != null) {
                        iDownloadListener.onFailed(new DownloadInfo(), new BaseException());
                    }
                    C1370670lfC c1370670lfC = C1370670lfC.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[BeatDownload] ImagesBeatDownloadHelper:downloadBeat onFailed imageBeatUrl: ");
                    sb2.append(str);
                    sb2.append(", imageBeatPath: ");
                    sb2.append(str2);
                    sb2.append(", e: ");
                    if (baseException != null) {
                        message = baseException.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    C1G59.LJI(c1370670lfC, StringBuilderCache.release(sb2));
                }
            });
            downloadTaskWith.download();
            return;
        }
        absDownloadListener.onFailed(new DownloadInfo(), new BaseException());
    }
}
