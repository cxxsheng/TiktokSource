package X;

import O.O;
import android.graphics.Typeface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0KlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531090KlU implements IDownloadListener {
    public static final C531090KlU a = new C531090KlU();
    public static boolean b;
    public static Typeface c;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.LJI());
        sb.append("/nearby/TextFontType");
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append(File.separator);
        sb.append("foundertype.ttf");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) throws Throwable {
        if (downloadInfo != null) {
            downloadInfo.getName();
        }
        try {
            new StringBuilder();
            C0HQ1.LIZIZ(new File(O.C(LIZIZ(), ".zip")), new File(LIZ()));
            b = true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.dia.do.nea19", "osuc3", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed: ");
        if (baseException != null) {
            message = baseException.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        StringBuilderCache.release(sb);
    }
}
