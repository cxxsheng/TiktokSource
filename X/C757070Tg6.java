package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757070Tg6 implements C1I2B<C757090Tg8> {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.C1I2B
    public final BaseVideoQualityParams execute() {
        return new C757090Tg8(this.LIZ, this.LIZIZ);
    }

    public C757070Tg6(String processorName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        this.LIZ = processorName;
        this.LIZIZ = "Default";
    }
}
