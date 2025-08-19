package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import com.ss.android.vesdk.VEDownloaderConfig;
import com.ss.android.vesdk.VEFileDownloader;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542480L9f {
    public static final ConcurrentHashMap<String, VEFileDownloadListenerWrapper> LIZ = new ConcurrentHashMap<>(4);
    public static Function1<? super String, Unit> LIZIZ;
    public static C542500L9h LIZJ;

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Function1<? super String, Unit> function1 = LIZIZ;
        if (function1 != null) {
            function1.invoke(msg);
        }
    }

    public static void LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap<String, VEFileDownloadListenerWrapper> concurrentHashMap = LIZ;
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = concurrentHashMap.get(url);
        if (vEFileDownloadListenerWrapper != null) {
            vEFileDownloadListenerWrapper.LIZIZ.destroyFileDownload();
        }
        concurrentHashMap.remove(url);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFileDownloader destroyFileDownloader ");
        sb.append(url);
        sb.append(" use time=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        LIZJ(StringBuilderCache.release(sb));
    }

    public static boolean LIZ(long j, long j2, String url, String dir, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dir, "dir");
        VEFileDownloader vEFileDownloader = new VEFileDownloader();
        VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper = new VEFileDownloadListenerWrapper(url, vEFileDownloader, LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFileDownloader url=");
        sb.append(url);
        sb.append(", dir=");
        sb.append(dir);
        sb.append(", cachePath=");
        sb.append(str);
        sb.append(", externalFirstSegOffset=");
        sb.append(j);
        sb.append(", externalMediaSize=");
        sb.append(j2);
        LIZJ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, String> map = new HashMap<>();
        String userTTToken = C2268221DjV.LIZ().getAccountService().getUserTTToken();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getTToken = ");
        sb2.append(userTTToken);
        LIZJ(StringBuilderCache.release(sb2));
        String str2 = "";
        if (userTTToken == null) {
            userTTToken = "";
        }
        map.put("X-Tt-Token", userTTToken);
        String sDKVersion = C2268221DjV.LIZ().getAccountService().getSDKVersion();
        if (sDKVersion != null) {
            str2 = sDKVersion;
        }
        map.put("sdk-version", str2);
        VEDownloaderConfig vEDownloaderConfig = new VEDownloaderConfig(url, dir, null, str, j, j2);
        vEDownloaderConfig.headerParams = map;
        vEDownloaderConfig.maxNetworkTimeout = 3000;
        boolean zCreateFileDownload = vEFileDownloader.createFileDownload(vEDownloaderConfig, vEFileDownloadListenerWrapper);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("createFileDownloader finish use=");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb3.append(" result=");
        sb3.append(zCreateFileDownload);
        LIZJ(StringBuilderCache.release(sb3));
        LIZ.put(url, vEFileDownloadListenerWrapper);
        return zCreateFileDownload;
    }
}
