package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382731I9c implements C1I2B<VEVideoEncodeConfigParams> {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.C1I2B
    public final BaseVideoQualityParams execute() {
        return new VEVideoEncodeConfigParams(this.LIZ, this.LIZIZ);
    }

    public C2382731I9c(String processorName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        this.LIZ = processorName;
        this.LIZIZ = "Default";
    }
}
