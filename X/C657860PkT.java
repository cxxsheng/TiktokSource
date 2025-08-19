package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657860PkT {
    public static final /* synthetic */ int LIZ = 0;

    public final void LIZ(final String str, final String key, final String exportDiar, final int i, final Function1<? super Integer, Unit> progressCb, final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(exportDiar, "exportDiar");
        Intrinsics.checkNotNullParameter(progressCb, "progressCb");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(str)) {
            C652010Pb2.LJ("prefech url is empty");
            return;
        }
        File file = new File(exportDiar);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(exportDiar);
        sb.append(key);
        sb.append(".mp4");
        final String strRelease = StringBuilderCache.release(sb);
        File file2 = new File(strRelease);
        if (file2.exists()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(file2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mu.do.ktv22", "dow", "java/lang/Exception", ProfileManager.VERSION);
                C652010Pb2.LJ("delete fail");
            }
        }
        final DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(key);
        sb2.append(".mp4");
        downloadTaskWith.name(StringBuilderCache.release(sb2));
        downloadTaskWith.savePath(exportDiar);
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0PkS
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                callback.invoke(strRelease);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                if (downloadInfo != null) {
                    progressCb.invoke(Integer.valueOf(downloadInfo.getDownloadProcess()));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                int i2 = i;
                if (i2 > 0) {
                    this.LIZ(str, key, exportDiar, i2 - 1, progressCb, callback);
                } else {
                    callback.invoke(null);
                }
            }
        });
        Single.create(new SingleOnSubscribe() { // from class: X.0Dd8
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Object> singleEmitter) {
                downloadTaskWith.download();
            }
        }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
    }
}
