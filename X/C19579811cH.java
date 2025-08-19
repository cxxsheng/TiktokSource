package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;

/* renamed from: X.11cH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19579811cH {
    public static String LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
        sb.append("/temp/apks");
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(Context context, AbsDownloadTask absDownloadTask) {
        if (context != null && absDownloadTask != null) {
            int i = absDownloadTask.LIZIZ;
            if (absDownloadTask.getMainThreadListener() != null) {
                Downloader.getInstance(context).removeMainThreadListener(i, absDownloadTask.getMainThreadListener());
            }
            if (absDownloadTask.LJJI != null) {
                Downloader.getInstance(context).removeSubThreadListener(i, absDownloadTask.LJJI);
            }
            if (absDownloadTask.LJJIFFI != null) {
                Downloader.getInstance(context).removeNotificationListener(i, absDownloadTask.LJJIFFI);
            }
        }
    }
}
