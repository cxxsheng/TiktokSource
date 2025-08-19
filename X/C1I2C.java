package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I2C, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1I2C<R extends BaseVideoQualityParams> implements C1I2B<R> {
    public final C1I2B<R> LIZ;

    public abstract void LIZ(R r);

    @Override // X.C1I2B
    public final R execute() {
        R r = (R) this.LIZ.execute();
        r.setStrategyName(getName());
        LIZ(r);
        return r;
    }

    public C1I2C(C1I2B<R> preStrategy) {
        Intrinsics.checkNotNullParameter(preStrategy, "preStrategy");
        this.LIZ = preStrategy;
    }
}
