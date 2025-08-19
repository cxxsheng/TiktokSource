package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756400Tf1 extends C1I2C<C757090Tg8> {
    public final Pair<Integer, Integer> LIZIZ;
    public final Pair<Integer, Integer> LIZJ;
    public final String LIZLLL;
    public final InfiniPackData LJ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZLLL;
    }

    @Override // X.C1I2C
    public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
        C0TMH c0tmhLIZIZ;
        C757090Tg8 baseParams = (C757090Tg8) baseVideoQualityParams;
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        if (this.LJ.getSyntheticData().is4To3Mode() && (c0tmhLIZIZ = C0TMG.LIZIZ(this.LJ)) != null) {
            baseParams.setOutputSize(new CompileConfigResolution(c0tmhLIZIZ.LIZ.getFirst().intValue(), c0tmhLIZIZ.LIZ.getSecond().intValue()));
            return;
        }
        Pair<Integer, Integer> pairLIZ = C0TSR.LIZ(this.LJ);
        ToolsLogBusiness.InfiniWYSWYG infiniWYSWYG = ToolsLogBusiness.InfiniWYSWYG.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniWYSWYGSizeStrategyV2 origin ");
        sb.append(pairLIZ);
        sb.append(", down");
        sb.append(this.LIZIZ);
        sb.append(" , up");
        sb.append(this.LIZJ);
        C1G59.LJIILIIL(infiniWYSWYG, StringBuilderCache.release(sb));
        Pair<Integer, Integer> pair = C0TMG.LIZ(pairLIZ, this.LJ.getSyntheticData(), this.LIZJ, this.LIZIZ).LIZ;
        baseParams.setOutputSize(new CompileConfigResolution(pair.getFirst().intValue(), pair.getSecond().intValue()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C756400Tf1(C1I2B strategy, InfiniPackData initParams, Pair downSamplingSize, Pair upSamplingSize) {
        super(strategy);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        Intrinsics.checkNotNullParameter(downSamplingSize, "downSamplingSize");
        Intrinsics.checkNotNullParameter(upSamplingSize, "upSamplingSize");
        this.LIZIZ = downSamplingSize;
        this.LIZJ = upSamplingSize;
        this.LIZLLL = "V2:WYSWYG";
        this.LJ = initParams;
    }
}
