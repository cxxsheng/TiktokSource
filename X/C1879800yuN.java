package X;

import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.ilasdk.jni.AEFlipMode;
import com.bytedance.ilasdk.jni.AEPixelFormat;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879800yuN extends AbstractTarotTask<C1879630yu6> {
    public final String LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879800yuN(C1879950yuc dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "ImageExtractFeatureTask";
        this.LJ = true;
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

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLJ(java.lang.Boolean.valueOf(r4), r23.LIZLLL) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLJ(java.lang.Boolean.valueOf(r4), r23.LIZLLL) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e5, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLJ(java.lang.Boolean.valueOf(r4), r23.LIZLLL) != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0107, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLJ(java.lang.Boolean.valueOf(r4), r23.LIZLLL) != false) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00eb  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback<X.C1879630yu6> r19, X.C1879630yu6 r20, int r21, final X.C1880290yvA r22, final X.C1880220yv3 r23) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1879800yuN.LIZJ(com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback, java.lang.Object, int, X.0yvA, X.0yv3):void");
    }
}
