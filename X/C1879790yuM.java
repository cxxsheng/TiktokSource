package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.ilasdk.jni.AEFlipMode;
import com.bytedance.ilasdk.jni.AEPixelFormat;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0yuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879790yuM extends AsyncProcessor<C1879630yu6> {
    public volatile Asset LJ;
    public final String LJFF;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.VideoExtractFeatureProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    public final CoroutineDispatcher LJ() {
        return ExecutorsKt.from(DefaultSchedules.LIZIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879790yuM(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJFF = TarotProcessorScene.VideoExtractFeatureProcessorScene.getScene();
    }

    public final List<ILAImageBuffer> LJII(List<C1879820yuP> list) {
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

    /* JADX WARN: Removed duplicated region for block: B:105:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C1880220yv3 r33, X.C1880290yvA r34, X.C1879630yu6 r35, kotlin.coroutines.Continuation r36) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1879790yuM.LIZLLL(X.0yv3, X.0yvA, X.0yu6, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
