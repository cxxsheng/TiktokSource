package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.TarotDraftCopyException;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileTask;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.ALambdaS45S0200100_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880140yuv extends AbstractTarotTask<C1879630yu6> {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZJ;
    public final ReentrantLock LIZLLL;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final void LJFF() {
        if (this.LIZLLL.isLocked()) {
            try {
                this.LIZLLL.unlock();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.vi.vid216", "relloc2", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0UAS.LIZIZ, e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1880140yuv(VideoCompileTask dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "VideoPreCopyTask";
        this.LIZLLL = new ReentrantLock();
    }

    public final Uri LJ(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(c1880220yv3.LIZ);
        String str = c1880220yv3.LIZ;
        String str2 = c1879630yu6.LJI().LIZIZ.LJIILLIIL;
        DraftResourceType draftResourceType = DraftResourceType.INFINI_PREVIEW;
        String strLIZ = C1893310zGA.LIZ(str, str2, draftResourceType.getNameSpace());
        File file = new File(strLIZ);
        if (file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copyFile: ");
            sb.append(strLIZ);
            sb.append(", has cache jump this copy task ");
            C1880170yuy.LIZ(StringBuilderCache.release(sb));
            Uri uriFromFile = Uri.fromFile(file);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            return uriFromFile;
        }
        File fileLIZJ = draftPathServiceLJ.LIZJ(c1879630yu6.LJI().LIZIZ.LJIILLIIL, strLIZ, draftResourceType);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("copyFile: ");
        sb2.append(strLIZ);
        sb2.append(", srcFilePath:");
        sb2.append(c1879630yu6.LIZIZ.LJIILLIIL);
        sb2.append(", newFileName:");
        sb2.append(strLIZ);
        sb2.append(" cost time: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1880170yuy.LIZ(StringBuilderCache.release(sb2));
        if (fileLIZJ != null) {
            CreativeMonitorExperiment.LJII("tarot_pre_copy_duration", new ALambdaS45S0200100_37(jCurrentTimeMillis, this, fileLIZJ, 4));
            Uri uriFromFile2 = Uri.fromFile(fileLIZJ);
            Intrinsics.checkNotNullExpressionValue(uriFromFile2, "fromFile(...)");
            return uriFromFile2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("copyFile: ");
        sb3.append(strLIZ);
        sb3.append(", copy file failed");
        C1880170yuy.LIZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("copyFile: ");
        sb4.append(strLIZ);
        sb4.append(", copy file failed");
        throw new TarotDraftCopyException(StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback<X.C1879630yu6> r10, X.C1879630yu6 r11, final int r12, final X.C1880290yvA r13, final X.C1880220yv3 r14) {
        /*
            r9 = this;
            r5 = r11
            X.0yu6 r5 = (X.C1879630yu6) r5
            java.lang.String r0 = "taskCallback"
            r7 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "taskContext"
            r4 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "pipelineContext"
            r6 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r5 == 0) goto L35
            java.lang.Integer r0 = r6.LIZJ
            r8 = r12
            r3 = r9
            if (r0 == 0) goto L36
            int r1 = r0.intValue()
            r0 = 49
            if (r1 != r0) goto L36
        L25:
            r0 = r8 & 1
            if (r0 != 0) goto L43
            java.util.concurrent.Executor r0 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZJ()
            com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoPreCopyTask$handleResult$2 r2 = new com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoPreCopyTask$handleResult$2
            r2.<init>()
            r0.execute(r2)
        L35:
            return
        L36:
            X.0Ted r1 = r5.LIZIZ
            boolean r0 = r1.LJIIL
            if (r0 != 0) goto L43
            boolean r0 = r1.LIZ()
            if (r0 != 0) goto L43
            goto L25
        L43:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C1108550eqQ.LIZ
            com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoPreCopyTask$handleResult$1 r2 = new com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoPreCopyTask$handleResult$1
            r2.<init>(r7)
            r1 = 1045220557(0x3e4ccccd, float:0.2)
            r0 = 1053609165(0x3ecccccd, float:0.4)
            X.C1108550eqQ.LIZ(r2, r1, r0)
            r0 = r8 | 1
            r7.onResult(r0, r5)
            X.0yvG r1 = r6.LJFF
            if (r1 == 0) goto L35
            java.lang.String r0 = r3.LIZJ
            r1.LIZIZ(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1880140yuv.LIZJ(com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback, java.lang.Object, int, X.0yvA, X.0yv3):void");
    }
}
