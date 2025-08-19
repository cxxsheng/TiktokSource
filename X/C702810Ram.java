package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEUtils;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.ALambdaS1S1102200_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ram, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702810Ram {
    public final MediaModel LIZ;
    public final boolean LIZIZ;
    public final VEUtils.VEVideoFileInfo LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public volatile CountDownLatch LJFF;

    public static final void LIZ(String str) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixContentProcessTaskCompile ");
        sb.append(str);
        C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C702850Raq LIZLLL(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C702810Ram.LIZLLL(java.lang.String):X.0Raq");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC702860Rar LIZJ(com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper r13, X.C702850Raq r14) throws java.lang.InterruptedException {
        /*
            r12 = this;
            java.lang.String r0 = "compressor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "processResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = X.C1FEZ.LIZ()
            java.io.File r0 = r0.sv()
            java.lang.String r1 = r0.getPath()
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r8 = r14.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r2 = X.C0RYX.LIZ()
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r0 = r14.LIZLLL
            int r5 = r0.LJFF()
            r4 = 1
            r3 = 0
            if (r2 <= 0) goto L75
            if (r5 <= r2) goto L83
        L2b:
            long r5 = java.lang.System.currentTimeMillis()
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r8)
            X.1ANJ r7 = X.C1ANK.LIZ(r2, r1, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start path:"
            r2.append(r0)
            java.lang.String r0 = r8.LJI(r4)
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            LIZ(r0)
            kotlin.jvm.internal.Ref$FloatRef r11 = new kotlin.jvm.internal.Ref$FloatRef
            r11.<init>()
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r0.<init>(r4)
            r10 = r12
            r10.LJFF = r0
            kotlin.jvm.internal.Ref$BooleanRef r9 = new kotlin.jvm.internal.Ref$BooleanRef
            r9.<init>()
            java.lang.String[] r2 = new java.lang.String[r4]
            java.lang.String r0 = r8.LJI(r3)
            r2[r3] = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r2)
            X.0Rap r4 = new X.0Rap
            r4.<init>()
            r13.LIZIZ(r0, r7, r4)
            goto L85
        L75:
            r2 = 51
            r0 = 75
            if (r2 > r5) goto L83
            if (r5 >= r0) goto L80
            int r2 = r5 / 2
            goto L2b
        L80:
            int r2 = r5 / 3
            goto L2b
        L83:
            r2 = r5
            goto L2b
        L85:
            java.util.concurrent.CountDownLatch r0 = r10.LJFF     // Catch: java.lang.InterruptedException -> L8d
            if (r0 == 0) goto L9e
            r0.await()     // Catch: java.lang.InterruptedException -> L8d
            goto L9e
        L8d:
            r5 = move-exception
            java.lang.String r4 = "java/lang/InterruptedException"
            java.lang.String r3 = "1"
            java.lang.String r2 = "c.s.a.u.aw.al.pe.mix15"
            java.lang.String r0 = "com4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r0, r4, r3)
            X.0GKw r0 = X.C418110GKw.LIZIZ
            X.C1G59.LJIIIZ(r0, r5)
        L9e:
            r0 = 0
            r10.LJFF = r0
            boolean r0 = r9.element
            if (r0 == 0) goto Ld6
            r8.b = r1
            r0 = 0
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIJ(r1, r0)
            r8.B = r0
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo r5 = com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension.LJIIL(r1)
            long r3 = r5.getDuration()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Ld3
            long r3 = r5.getDuration()
            long r1 = r8.c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Ld3
            long r0 = r5.getDuration()
            r8.c = r0
            long r0 = r5.getDuration()
            r8.LJIIJ(r0)
        Ld3:
            X.0Ray r0 = X.C702930Ray.LIZ
            return r0
        Ld6:
            X.0Ras r2 = new X.0Ras
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "VEException"
            r1.<init>(r0)
            r2.<init>(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C702810Ram.LIZJ(com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper, X.0Raq):X.0Rar");
    }

    public static void LIZIZ(int i, long j, C1ANJ c1anj) {
        CreativeMonitorExperiment.LJII("av_ve_import_compile", new ALambdaS1S1102200_16(i, 0L, j, c1anj, 0, "", 5));
    }

    public C702810Ram(MediaModel sourceMediaModel, boolean z, VEUtils.VEVideoFileInfo vEVideoFileInfo, boolean z2) {
        Intrinsics.checkNotNullParameter(sourceMediaModel, "sourceMediaModel");
        this.LIZ = sourceMediaModel;
        this.LIZIZ = z;
        this.LIZJ = vEVideoFileInfo;
        this.LIZLLL = z2;
        String fileLocalUriPath = sourceMediaModel.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        this.LJ = fileLocalUriPath;
    }
}
