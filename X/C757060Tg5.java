package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757060Tg5 implements C1I2B<C757080Tg7> {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.C1I2B
    public final BaseVideoQualityParams execute() {
        return new C757080Tg7(this.LIZ, this.LIZIZ);
    }

    public C757060Tg5(String processorName) {
        Intrinsics.checkNotNullParameter(processorName, "processorName");
        this.LIZ = processorName;
        this.LIZIZ = "Default";
    }
}
