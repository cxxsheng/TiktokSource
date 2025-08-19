package X;

import Y.AComparatorS98S0000000_49;
import com.facebook.keyframes.model.KFAnimation;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1ERI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERI {
    public final int LIZ;
    public final int LIZIZ;
    public final List<KFAnimation> LIZJ;
    public final KFAnimation LIZLLL;

    public C1ERI(int i, int i2, List<KFAnimation> list) {
        boolean z;
        Integer numValueOf = Integer.valueOf(i);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        C1ERJ.LIZ(numValueOf, "group_id", z);
        this.LIZ = numValueOf.intValue();
        this.LIZIZ = i2;
        AComparatorS98S0000000_49 aComparatorS98S0000000_49 = KFAnimation.LIZLLL;
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, aComparatorS98S0000000_49);
        }
        this.LIZLLL = C1ERK.LIZ(list, KFAnimation.PropertyType.ANCHOR_POINT);
        List<KFAnimation> listLIZ = C1ERX.LIZ(list);
        C1ERJ.LIZ(listLIZ, "animations", list.size() > 0);
        this.LIZJ = listLIZ;
    }
}
