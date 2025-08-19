package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rRG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1592670rRG extends AbstractC1592710rRK<AbstractC1592790rRS, Integer> {
    public final int LIZ = UtilityKotlinExtentionsKt.LJIIJ(100);
    public final float LIZIZ = C1869107Dq.LIZ().LJ;
    public final float LIZJ = C1869107Dq.LIZ().LIZLLL;
    public final float LIZLLL = C1869107Dq.LIZ().LIZJ;

    public abstract int LIZLLL();

    public abstract int LJFF();

    @Override // X.AbstractC1592710rRK
    public final BaseStyleSettingModel<AbstractC1592790rRS> LIZ() {
        return C1592680rRH.LIZIZ;
    }

    public final int LIZJ() {
        return (int) (((((C1621630sBy.LJIL() - C1621630sBy.LJJII()) - UtilityKotlinExtentionsKt.LJIIJ(330)) - LJFF()) - LIZLLL()) * (1 - this.LIZJ));
    }

    public final int LJ() {
        return LJFF() + ((int) (((((C1621630sBy.LJIL() - C1621630sBy.LJJII()) - UtilityKotlinExtentionsKt.LJIIJ(330)) - LJFF()) - LIZLLL()) * this.LIZJ));
    }

    @Override // X.AbstractC1592710rRK
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final Integer LIZIZ(AbstractC1592790rRS style) {
        int iLJ;
        int iLJ2;
        float fLIZJ;
        float f;
        Intrinsics.checkNotNullParameter(style, "style");
        if (LIZJ() < 0) {
            return Integer.valueOf(LJ());
        }
        if (Intrinsics.areEqual(style, C1592890rRc.LIZ)) {
            iLJ2 = LJ();
            fLIZJ = LIZJ();
            f = this.LIZLLL;
        } else if (Intrinsics.areEqual(style, C1592880rRb.LIZ)) {
            iLJ2 = LJ();
            fLIZJ = LIZJ();
            f = this.LIZIZ;
        } else {
            if (Intrinsics.areEqual(style, C1592900rRd.LIZ)) {
                iLJ = LJ();
                return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(iLJ, this.LIZ));
            }
            throw new NoWhenBranchMatchedException();
        }
        iLJ = iLJ2 + ((int) (fLIZJ * f));
        return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(iLJ, this.LIZ));
    }
}
