package X;

/* renamed from: X.0iFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239490iFc {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:23:0x0061, B:25:0x0067, B:22:0x0056, B:9:0x000a, B:11:0x0018, B:12:0x001d, B:15:0x0033, B:17:0x0039, B:19:0x0046, B:20:0x0048), top: B:31:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ() {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDownloadComponentTask.b     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L7
            monitor-exit(r6)
            return
        L7:
            r5 = 1
            com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDownloadComponentTask.b = r5     // Catch: java.lang.Throwable -> L74
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.DownloadMultiProcessModeOpt.LIZ     // Catch: java.lang.Throwable -> L55
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L55
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L55
            int r2 = r0.intValue()     // Catch: java.lang.Throwable -> L55
            if (r2 <= 0) goto L1d
            r1 = 0
            r0 = 0
            com.ss.android.socialbase.downloader.utils.DownloadUtils.setMultiProcessMode(r2, r1, r0)     // Catch: java.lang.Throwable -> L55
        L1d:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L55
            android.content.Context r3 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L55
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDownloadMonitorConfigV2.LIZ     // Catch: java.lang.Throwable -> L55
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L55
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L55
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L61
            if (r3 == 0) goto L61
            boolean r0 = com.ss.android.ugc.aweme.lego.utils.ProcessUtils.isMainProcess(r3)     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L61
            X.11d3 r2 = X.C19584611d3.LIZ()     // Catch: java.lang.Throwable -> L55
            X.0iFf r1 = new X.0iFf     // Catch: java.lang.Throwable -> L55
            r1.<init>()     // Catch: java.lang.Throwable -> L55
            X.11d4 r0 = r2.LIZ     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L48
            r2.LIZ = r1     // Catch: java.lang.Throwable -> L55
        L48:
            com.ss.android.socialbase.downloader.downloader.Downloader r1 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r3)     // Catch: java.lang.Throwable -> L55
            X.0iFd r0 = new X.0iFd     // Catch: java.lang.Throwable -> L55
            r0.<init>()     // Catch: java.lang.Throwable -> L55
            r1.setDownloadMonitorListener(r0)     // Catch: java.lang.Throwable -> L55
            goto L61
        L55:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.le.ta.all4.InitDownloadComponentTask$Companion"
            java.lang.String r2 = "initDownload"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L74
        L61:
            boolean r0 = com.ss.android.ugc.aweme.experiment.FeedPreloadRequestLinkOptAB.LIZ(r5)     // Catch: java.lang.Throwable -> L74
            if (r0 != 0) goto L72
            com.ss.android.ugc.aweme.app.IInitAllService r1 = com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl.LJJI()     // Catch: java.lang.Throwable -> L74
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()     // Catch: java.lang.Throwable -> L74
            r1.LJIIZILJ(r0)     // Catch: java.lang.Throwable -> L74
        L72:
            monitor-exit(r6)
            return
        L74:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1239490iFc.LIZ():void");
    }
}
