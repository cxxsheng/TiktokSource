package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAW, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IAW implements C1I2B<C1IAV> {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.C1I2B
    public final BaseVideoQualityParams execute() {
        return new C1IAV(this.LIZ, this.LIZIZ);
    }

    public C1IAW(String processorName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        this.LIZ = processorName;
        this.LIZIZ = "Default";
    }
}
