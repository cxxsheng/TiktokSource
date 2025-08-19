package X;

import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;
import com.ss.android.ugc.aweme.property.TarotExtractFrameNewRatioConfig;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0yue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879970yue extends AsyncProcessor<C1879630yu6> {
    public final String LJ;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.VideoRecommendFrameProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    public final CoroutineDispatcher LJ() {
        return ExecutorsKt.from(DefaultSchedules.LJ());
    }

    public final Pair<Integer, Integer> LJIIIIZZ() {
        if (ExtractFeatureOptV2.LIZ()) {
            return TuplesKt.to(Integer.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZJ()), Integer.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZ()));
        }
        return TuplesKt.to(256, 256);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879970yue(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.VideoRecommendFrameProcessorScene.getScene();
    }

    public final Pair<Integer, Integer> LJII(C756160Ted c756160Ted) {
        int i;
        Integer numValueOf;
        int i2;
        Pair pair = TuplesKt.to(LJIIIIZZ().getFirst(), LJIIIIZZ().getSecond());
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i3 = c756160Ted.LIZ;
        if (i3 != 0 && (i = c756160Ted.LIZIZ) != 0) {
            int i4 = c756160Ted.LIZLLL;
            if (i4 != 90 && i4 != 270) {
                numValueOf = Integer.valueOf(i3);
                i2 = c756160Ted.LIZIZ;
            } else {
                numValueOf = Integer.valueOf(i);
                i2 = c756160Ted.LIZ;
            }
            Pair pair2 = TuplesKt.to(numValueOf, Integer.valueOf(i2));
            int iIntValue3 = ((Number) pair2.getFirst()).intValue();
            int iIntValue4 = ((Number) pair2.getSecond()).intValue();
            if (C1294640jgZ.LIZ()) {
                float f = iIntValue;
                float f2 = iIntValue2;
                if (f / f2 < c756160Ted.LIZ / c756160Ted.LIZIZ) {
                    return TuplesKt.to(Integer.valueOf((int) ((f2 * iIntValue3) / iIntValue4)), Integer.valueOf(iIntValue2));
                }
                return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf((int) ((f * iIntValue4) / iIntValue3)));
            }
            float f3 = iIntValue;
            float f4 = iIntValue2;
            if (f3 / f4 > c756160Ted.LIZ / c756160Ted.LIZIZ) {
                return TuplesKt.to(Integer.valueOf((int) ((f4 * iIntValue3) / iIntValue4)), Integer.valueOf(iIntValue2));
            }
            return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf((int) ((f3 * iIntValue4) / iIntValue3)));
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2 A[Catch: all -> 0x024c, TryCatch #0 {all -> 0x024c, blocks: (B:30:0x0057, B:33:0x0089, B:44:0x00a9, B:46:0x00ac, B:49:0x00ba, B:52:0x00bf, B:54:0x00c3, B:55:0x00c6, B:57:0x00cf, B:58:0x00dc, B:60:0x00df, B:62:0x00f0, B:64:0x0103, B:65:0x010a, B:66:0x010b, B:68:0x017a, B:69:0x0187, B:71:0x01a2, B:73:0x01a8, B:77:0x01b9, B:80:0x0211, B:82:0x0244, B:78:0x01fc, B:37:0x0094, B:40:0x009d, B:41:0x00a2), top: B:88:0x0057 }] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(final X.C1880290yvA r24, final X.C1880220yv3 r25, X.C1879630yu6 r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1879970yue.LIZLLL(X.0yvA, X.0yv3, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
