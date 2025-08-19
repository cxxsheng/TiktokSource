package X;

import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589840rMh {
    public final C1590200rNH LIZ;
    public final C1590200rNH LIZIZ;
    public final C1590200rNH LIZJ;

    public final C1590200rNH LIZ(PSMessageHeatState heatState) {
        Intrinsics.checkNotNullParameter(heatState, "heatState");
        int i = C1589760rMZ.LIZ[heatState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return this.LIZJ;
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public C1589840rMh(C1590200rNH hotPollConfig, C1590200rNH normalPollConfig, C1590200rNH coldPollConfig) {
        Intrinsics.checkNotNullParameter(hotPollConfig, "hotPollConfig");
        Intrinsics.checkNotNullParameter(normalPollConfig, "normalPollConfig");
        Intrinsics.checkNotNullParameter(coldPollConfig, "coldPollConfig");
        this.LIZ = hotPollConfig;
        this.LIZIZ = normalPollConfig;
        this.LIZJ = coldPollConfig;
    }
}
