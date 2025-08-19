package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.cacheModule.CacheSettings;
import com.bytedance.vcloud.cacheModule.PlaylistDownloader;
import com.bytedance.vcloud.cacheModule.PlaylistDownloaderManager;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderManager;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.1Hlf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371481Hlf {
    public PlaylistLoaderManager LIZ;
    public PlaylistDownloaderManager LIZIZ;
    public boolean LIZJ;

    public static void LIZJ(String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set CacheDir:");
            sb.append(str);
            TTVideoEngineLog.i("DataLoaderHelperAdapter", StringBuilderCache.release(sb));
        }
        CacheSettings.getInstance().setStringOption(CacheSettings.OptionKey.CACHE_DIR, str);
    }

    public final boolean LIZ(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        PlaylistDownloader.DownloadLogInfo downloadLogInfo;
        if (aVMDLDataLoaderNotifyInfo == null || aVMDLDataLoaderNotifyInfo.logInfo == null) {
            return false;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDownloadCompleted, logInfo:");
            sb.append(aVMDLDataLoaderNotifyInfo.logInfo);
            TTVideoEngineLog.d("DataLoaderHelperAdapter", StringBuilderCache.release(sb));
        }
        if (this.LIZIZ == null || (downloadLogInfo = PlaylistDownloader.parseDownloadLogInfo(aVMDLDataLoaderNotifyInfo.logInfo)) == null) {
            return false;
        }
        return this.LIZIZ.onDownloadStatusChanged(downloadLogInfo.key, PlaylistDownloader.DownloadStatus.Completed, aVMDLDataLoaderNotifyInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo r13) throws java.lang.NumberFormatException {
        /*
            r12 = this;
            r11 = 0
            if (r13 == 0) goto L9c
            java.lang.String r0 = r13.logInfo
            if (r0 == 0) goto L9c
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()
            java.lang.String r6 = "DataLoaderHelperAdapter"
            if (r0 == 0) goto L36
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "onLoaderProgress : parameter = "
            r2.<init>(r0)
            long r0 = r13.parameter
            r2.append(r0)
            java.lang.String r0 = ", info.what"
            r2.append(r0)
            int r0 = r13.what
            r2.append(r0)
            java.lang.String r0 = " , log info: "
            r2.append(r0)
            java.lang.String r0 = r13.logInfo
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r6, r0)
        L36:
            java.lang.String r1 = r13.logInfo
            java.lang.String r0 = ","
            java.lang.String[] r1 = r1.split(r0)
            r0 = 2
            r5 = r1[r0]
            r9 = -1
            r0 = r1[r11]     // Catch: java.lang.Exception -> L53
            long r7 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L53
            r0 = 1
            r0 = r1[r0]     // Catch: java.lang.Exception -> L51
            long r9 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L51
            goto L61
        L51:
            r4 = move-exception
            goto L56
        L53:
            r4 = move-exception
            r7 = -1
        L56:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.tt.dat45"
            java.lang.String r0 = "oloa1end"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L61:
            int r1 = r13.what
            r0 = 4
            if (r1 == r0) goto L70
            r1 = 0
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L9c
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 != 0) goto L9c
        L70:
            long r3 = r13.parameter
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L9c
            com.bytedance.vcloud.cacheModule.PlaylistLoaderManager r0 = r12.LIZ
            if (r0 == 0) goto L9c
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()
            if (r0 == 0) goto L93
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "onLoaderProgress : AVMDLTaskTypePreloadTask completed："
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r6, r0)
        L93:
            com.bytedance.vcloud.cacheModule.PlaylistLoaderManager r1 = r12.LIZ
            com.bytedance.vcloud.cacheModule.PlaylistLoader$LoadStatus r0 = com.bytedance.vcloud.cacheModule.PlaylistLoader.LoadStatus.Completed
            boolean r0 = r1.onPreloadStatusChanged(r5, r0, r13)
            return r0
        L9c:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2371481Hlf.LIZIZ(com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo):boolean");
    }
}
