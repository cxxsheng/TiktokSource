package Y;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.XGroundAdEntrance;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes35.dex */
public class ACallableS67S0300000_39 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS67S0300000_39 aCallableS67S0300000_39) {
        ALog.i("XGroundAdEntrance", "xplay stop");
        ((XGroundPlayer) aCallableS67S0300000_39.l0).enableAudio(false);
        ((XGroundPlayer) aCallableS67S0300000_39.l0).stop();
        ((XGroundPlayer) aCallableS67S0300000_39.l0).reset();
        ((XGroundAdEntrance) aCallableS67S0300000_39.l1).d = null;
        Runnable runnable = (Runnable) aCallableS67S0300000_39.l2;
        if (runnable == null) {
            return null;
        }
        runnable.run();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS67S0300000_39 r13) {
        /*
            java.lang.Object r8 = r13.l0
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r7 = r13.l1
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r6 = r13.l2
            X.12EO r6 = (X.C12EO) r6
            r9 = 0
            r13 = 1
            if (r8 == 0) goto Lf7
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto Lf7
            java.lang.String r5 = X.C21410718ju.LIZJ(r8)
            int r0 = r8.size()
            if (r0 <= r13) goto Lfc
            int r0 = r8.size()
            java.util.List r12 = r8.subList(r13, r0)
        L28:
            X.12Kn r0 = X.C21410718ju.LIZIZ
            java.lang.String r3 = "getAbsolutePath(...)"
            java.lang.String r4 = "y+6T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJ/bJeiPYfy87Fdxb"
            if (r0 == 0) goto L53
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            bytedance.io.BdFile r0 = new bytedance.io.BdFile
            r0.<init>(r4)
            java.lang.String r0 = r0.getAbsolutePath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = "download"
            r1.append(r0)
            java.lang.String r11 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r11 != 0) goto L55
        L53:
            java.lang.String r11 = ""
        L55:
            int r0 = r11.length()
            if (r0 <= 0) goto Le5
            int r0 = r5.length()
            if (r0 <= 0) goto Le5
            if (r6 == 0) goto L66
            r6.LIZJ(r7)
        L66:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            X.12Kn r0 = X.C21410718ju.LIZIZ
            r10 = 0
            if (r0 == 0) goto Lfa
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            bytedance.io.BdFile r0 = new bytedance.io.BdFile
            r0.<init>(r4)
            java.lang.String r0 = r0.getAbsolutePath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r2.append(r0)
            java.lang.String r0 = java.io.File.separator
            r2.append(r0)
            java.lang.String r0 = "resource"
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L90:
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            r1.append(r5)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager r3 = com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager.INSTANCE
            com.ss.android.ugc.aweme.download.component_api.service.IDownloadService r1 = r3.getDownloadService()
            java.lang.Object r0 = r8.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask r2 = r1.with(r0)
            r2.LIZJ(r12)
            r2.name(r5)
            r2.needUnzip(r4, r13, r10)
            r2.savePath(r11)
            r2.autoDeleteAfterFailed(r13)
            java.lang.String r0 = "feed_3d_resource"
            r2.monitorScene(r0)
            r0 = 604800(0x93a80, double:2.98811E-318)
            r2.setCacheLifeTimeMax(r0)
            boolean r0 = r3.isAutoRemoveListener()
            r2.autoRemoveListener(r0)
            X.12Kh r0 = new X.12Kh
            r0.<init>()
            r2.subThreadListener(r0)
            X.12EP r0 = new X.12EP
            r0.<init>()
            r2.mainThreadListener(r0)
            com.ss.android.ugc.aweme.download.component_api.DownloadScene r0 = com.ss.android.ugc.aweme.download.component_api.DownloadScene.ZIP
            r2.download(r0)
        Le5:
            com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend r0 = X.C1544500qBZ.LJFF
            if (r0 == 0) goto Lf7
            java.util.concurrent.ExecutorService r1 = r0.getNormalThreadExecutor()
            if (r1 == 0) goto Lf7
            X.12EQ r0 = new X.12EQ
            r0.<init>()
            r1.execute(r0)
        Lf7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lfa:
            r0 = r10
            goto L90
        Lfc:
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS67S0300000_39.call$1(Y.ACallableS67S0300000_39):java.lang.Object");
    }

    public ACallableS67S0300000_39(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
