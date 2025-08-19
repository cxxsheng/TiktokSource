package X;

import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.ilasdk.jni.AEFlipMode;
import com.bytedance.ilasdk.jni.AEPixelFormat;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0yuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879780yuL extends AsyncProcessor<C1879630yu6> {
    public final String LJ;
    public volatile boolean LJFF;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.ImageExtractFeatureProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    public final List<TarotProcessorScene> LJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(TarotProcessorScene.ImageRecommendFrameProcessorScene);
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    public final CoroutineDispatcher LJ() {
        return ExecutorsKt.from(DefaultSchedules.LIZIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879780yuL(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.ImageExtractFeatureProcessorScene.getScene();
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02fa A[Catch: Exception -> 0x03d0, TRY_ENTER, TryCatch #0 {Exception -> 0x03d0, blocks: (B:136:0x02ad, B:137:0x02d0, B:139:0x02dc, B:148:0x02fa, B:151:0x0300, B:153:0x0329, B:154:0x032e), top: B:201:0x0254 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0300 A[Catch: Exception -> 0x03d0, TryCatch #0 {Exception -> 0x03d0, blocks: (B:136:0x02ad, B:137:0x02d0, B:139:0x02dc, B:148:0x02fa, B:151:0x0300, B:153:0x0329, B:154:0x032e), top: B:201:0x0254 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0158  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C1880220yv3 r38, X.C1880290yvA r39, X.C1879630yu6 r40, kotlin.coroutines.Continuation r41) {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1879780yuL.LIZLLL(X.0yv3, X.0yvA, X.0yu6, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
