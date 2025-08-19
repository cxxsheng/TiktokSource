package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.ilasdk.jni.AEFlipMode;
import com.bytedance.ilasdk.jni.AEPixelFormat;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879810yuO extends AbstractTarotTask<C1879630yu6> {
    public final String LIZJ;
    public volatile Asset LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public long LJI;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879810yuO(C1879930yua dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "VideoExtractFeatureTask";
        this.LJFF = true;
    }

    public final List<ILAImageBuffer> LJ(List<C1879820yuP> list) {
        byte[] bArrArray;
        ArrayList arrayList = new ArrayList();
        for (C1879820yuP c1879820yuP : list) {
            ByteBuffer byteBufferDuplicate = c1879820yuP.LIZ.duplicate();
            if (byteBufferDuplicate.hasArray()) {
                bArrArray = byteBufferDuplicate.array();
            } else {
                bArrArray = new byte[byteBufferDuplicate.remaining()];
                byteBufferDuplicate.get(bArrArray);
            }
            arrayList.add(new ILAImageBuffer(c1879820yuP.LIZIZ, c1879820yuP.LIZJ, c1879820yuP.LIZLLL, AEPixelFormat.RGBA8UNORM, c1879820yuP.LJ, AEFlipMode.FLIP_NONE, bArrArray, c1879820yuP.LJI, c1879820yuP.LJFF));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLJ(java.lang.Boolean.valueOf(r3), r24.LIZLLL) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLJ(java.lang.Boolean.valueOf(r3), r24.LIZLLL) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        r3 = X.C0UAS.LIZIZ;
        X.C1G59.LJIILIIL(r3, "VideoExtractFeatureTask start");
        r7 = r12.LIZ.LIZ.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, "toString(...)");
        r0 = kotlin.text.StringsKt__StringNumberConversionsKt.toLongOrNull(kotlin.text.StringsKt__StringsKt.substringAfterLast$default(r7, "/", (java.lang.String) null, 2, (java.lang.Object) null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b2, code lost:
    
        r17 = r0.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        if (r19.LJFF == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
    
        monitor-enter(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
    
        r17 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c1, code lost:
    
        if (r19.LJFF == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c3, code lost:
    
        r0 = com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager.LIZ;
        com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager.LJIIJ(java.lang.String.valueOf(r17), com.bytedance.ugc.glue.monitor.UGCMonitor.TYPE_VIDEO);
        r19.LJI = java.lang.System.currentTimeMillis();
        r19.LJFF = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d6, code lost:
    
        monitor-exit(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d7, code lost:
    
        r0 = com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager.LIZ;
        r1 = r12.LIZ.LIZ.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        r11 = com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager.LJI(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ea, code lost:
    
        if (r11 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ee, code lost:
    
        if (r19.LJ != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f0, code lost:
    
        r12.LJIIIIZZ(r11);
        r20.onResult(32, r12);
        LIZIZ().LIZLLL(r23);
        r19.LJ = true;
        X.C1G59.LJIILIIL(r3, "fa - xhgg -- video extract feature task hit cache, extract done");
        com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager.LJIIIIZZ(java.lang.String.valueOf(r17), com.ss.android.ugc.aweme.xray.feature.ExtractFeatureEventType.SUCCESS, com.bytedance.ugc.glue.monitor.UGCMonitor.TYPE_VIDEO, true, java.lang.System.currentTimeMillis() - r19.LJI, 0, "", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011f, code lost:
    
        r1 = r24.LJFF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0121, code lost:
    
        if (r1 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0123, code lost:
    
        r1.LIZIZ(r24, r19.LIZJ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0128, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0132, code lost:
    
        com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LIZIZ().execute(new X.RunnableC1879750yuI(r12, r19, r23, r24, r20, r17));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0140, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback<X.C1879630yu6> r20, X.C1879630yu6 r21, int r22, final X.C1880290yvA r23, final X.C1880220yv3 r24) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1879810yuO.LIZJ(com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback, java.lang.Object, int, X.0yvA, X.0yv3):void");
    }
}
