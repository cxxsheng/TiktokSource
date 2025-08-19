package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I9V, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I9V extends C1I2C<VEVideoEncodeConfigParams> {
    public final C1ANV LIZIZ;
    public final String LIZJ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZJ;
    }

    @Override // X.C1I2C
    public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
        VEVideoEncodeConfigParams baseParams = (VEVideoEncodeConfigParams) baseVideoQualityParams;
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        baseParams.setOutputSize(this.LIZIZ.LIZLLL);
        baseParams.setFps(this.LIZIZ.LJ);
        baseParams.setSupportHWEncoder(this.LIZIZ.LJFF);
        baseParams.setEncodeStandard(this.LIZIZ.LJI);
        baseParams.setExternalSettingsJsonStr(this.LIZIZ.LJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1I9V(C1I2B strategy, C1ANV initParams) {
        super(strategy);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZIZ = initParams;
        this.LIZJ = "Legacy";
    }
}
