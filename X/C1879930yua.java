package X;

import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoRecommendFrameTask$handleResult$1;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;
import com.ss.android.ugc.aweme.property.TarotExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.property.UploadExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879930yua extends AbstractTarotTask<C1879630yu6> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZJ;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Pair<Integer, Integer> LJFF() {
        if (C1294640jgZ.LIZ()) {
            return TuplesKt.to(Integer.valueOf(UploadExtractFrameNewRatioConfig.LIZ().LIZJ()), Integer.valueOf(UploadExtractFrameNewRatioConfig.LIZ().LIZ()));
        }
        if (ExtractFeatureOptV2.LIZ()) {
            return TuplesKt.to(Integer.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZJ()), Integer.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZ()));
        }
        return TuplesKt.to(256, 256);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879930yua(C1879840yuR dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "VideoRecommendFrameTask";
    }

    public final Pair<Integer, Integer> LJ(C756160Ted c756160Ted) {
        int i;
        Integer numValueOf;
        int i2;
        Pair pair = TuplesKt.to(LJFF().getFirst(), LJFF().getSecond());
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

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(final TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        boolean z;
        Integer num;
        final C1879630yu6 c1879630yu62 = c1879630yu6;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu62 != null) {
            TransmitHandler transmitHandler = C1108550eqQ.LIZ;
            C1108550eqQ.LIZ(new VideoRecommendFrameTask$handleResult$1(taskCallback), 0.3f, 0.3f);
            taskCallback.onResult(i, c1879630yu62);
            boolean z2 = false;
            if (C1877370yqS.LIZ(pipelineContext.LIZJ) && C0QMD.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            Integer num2 = pipelineContext.LIZJ;
            if ((num2 != null && num2.intValue() == 49) || (((num = pipelineContext.LIZJ) != null && num.intValue() == 14) || z)) {
                z2 = true;
            }
            if (ShortVideoContext.LJLLJ(Boolean.valueOf(z2), pipelineContext.LIZLLL)) {
                InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
                if (interfaceC1880350yvG != null) {
                    interfaceC1880350yvG.LIZIZ(pipelineContext, this.LIZJ);
                    return;
                }
                return;
            }
            DefaultSchedules.LJ().execute(new Runnable() { // from class: X.0yuh
                public CallbackRunnable _d_p;

                /* JADX WARN: Not initialized variable reg: 2, insn: 0x0226: IGET (r3 I:com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback<X.0yu6>) = (r2 I:X.0yuh) (LINE:524838) X.0yuh.d com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback, block:B:53:0x021b */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0065 A[Catch: all -> 0x021a, TryCatch #0 {all -> 0x021a, blocks: (B:3:0x0004, B:6:0x004c, B:18:0x006d, B:21:0x007b, B:24:0x0080, B:26:0x0084, B:27:0x0087, B:29:0x0090, B:30:0x009d, B:32:0x00a0, B:34:0x00b3, B:36:0x0143, B:37:0x0150, B:39:0x016b, B:41:0x0171, B:45:0x0184, B:48:0x01d8, B:50:0x0214, B:46:0x01c7, B:10:0x0057, B:13:0x0060, B:14:0x0065), top: B:55:0x0004 }] */
                /* JADX WARN: Type inference failed for: r2v0, types: [X.0yuh] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 584
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1880000yuh.run():void");
                }
            });
        }
    }
}
