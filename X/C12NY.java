package X;

import com.ss.android.ugc.aweme.common.circle.CircleManager;
import com.ss.android.ugc.aweme.common.circle.label.ICircleLabel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.12NY, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12NY implements ICircleLabel {
    public abstract int LJ();

    public abstract Integer LJFF(C19786812Nb c19786812Nb);

    public abstract Integer LJI();

    public abstract Integer LJII();

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final List<String> LIZIZ() {
        return C617102Mc.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZLLL() {
        return C617102Mc.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZ(C19786812Nb c19786812Nb) {
        int iIntValue;
        int iIntValue2;
        int iLJ;
        Integer numLJFF;
        Integer numLJI = LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        Integer numLJII = LJII();
        if (numLJII != null) {
            iIntValue2 = numLJII.intValue();
        } else {
            iIntValue2 = Integer.MIN_VALUE;
        }
        if (c19786812Nb != null && (numLJFF = LJFF(c19786812Nb)) != null) {
            iLJ = numLJFF.intValue();
        } else {
            iLJ = LJ();
        }
        if (iIntValue2 <= iIntValue) {
            if (iIntValue2 > iLJ || iLJ > iIntValue) {
                return false;
            }
            return true;
        }
        Lazy lazy = CircleManager.LIZ;
        CircleManager.LIZ();
        return false;
    }
}
