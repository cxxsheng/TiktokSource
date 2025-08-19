package com.bytedance.android.livesdk.gecko;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GeckoUtils {
    public static final GeckoUtils INSTANCE = new GeckoUtils();

    public final Observable<ILiveGeckoClient.DownloadEntry> findSourceFile(ILiveGeckoClient.DownloadEntry downloadEntry, String str) {
        Intrinsics.checkNotNullParameter(downloadEntry, "downloadEntry");
        if (downloadEntry instanceof ILiveGeckoClient.DownloadProgressEntry) {
            Observable<ILiveGeckoClient.DownloadEntry> observableJust = Observable.just(downloadEntry);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        if (downloadEntry instanceof ILiveGeckoClient.DownloadResultEntry) {
            ILiveGeckoClient.DownloadResultEntry downloadResultEntry = (ILiveGeckoClient.DownloadResultEntry) downloadEntry;
            File file = new File(downloadResultEntry.getPath(), str);
            if (file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("find file: ");
                sb.append(file.getAbsolutePath());
                ALogger.i("AAM.Source.GeckoUtils", StringBuilderCache.release(sb));
                boolean z = downloadResultEntry.LIZ;
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                Observable<ILiveGeckoClient.DownloadEntry> observableJust2 = Observable.just(new ILiveGeckoClient.DownloadResultEntry(z, absolutePath));
                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
                return observableJust2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("file not found: ");
            sb2.append(file.getAbsolutePath());
            Observable<ILiveGeckoClient.DownloadEntry> observableError = Observable.error(new Throwable(StringBuilderCache.release(sb2)));
            Intrinsics.checkNotNull(observableError);
            return observableError;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("can't handle type: ");
        sb3.append(downloadEntry.getClass().getName());
        Observable<ILiveGeckoClient.DownloadEntry> observableError2 = Observable.error(new Throwable(StringBuilderCache.release(sb3)));
        Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
        return observableError2;
    }
}
