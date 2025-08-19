package X;

import com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC899503Ws implements IFeedAdPowerDowngradeTask {
    public volatile int LIZ;

    public abstract void LIZLLL(int i, C960540azh c960540azh);

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask
    public final boolean LIZIZ(int i) {
        if ((i != 0 || i == this.LIZ) && i <= this.LIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask
    public final void LIZJ(int i, C960540azh model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (i != this.LIZ) {
            this.LIZ = i;
            LIZLLL(this.LIZ, model);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask
    public final float LIZ(int i, int i2, float f, float f2, C899603Wt config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (i * config.LJ()) + (i2 * config.LJII()) + (f * config.LIZ()) + (f2 * config.LIZIZ());
    }
}
