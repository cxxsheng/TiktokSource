package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B91, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B91 implements C1B94 {
    @Override // X.C1B94
    public final C2204291B8u LIZIZ(OScrollStateHelper recyclerViewScrollStateHelper, C1B99 focusParent, List<C2204291B8u> focusableCards) {
        int iCenterY;
        int iCenterY2;
        Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
        Intrinsics.checkNotNullParameter(focusParent, "focusParent");
        Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
        Rect rectLIZ = focusParent.LIZ();
        int i = recyclerViewScrollStateHelper.v;
        if (i == 0) {
            iCenterY = rectLIZ.centerX();
        } else {
            iCenterY = rectLIZ.centerY();
        }
        int i2 = UserPublishActiveness.INVALID_VALUE;
        C2204291B8u c2204291B8u = null;
        for (C2204291B8u c2204291B8u2 : focusableCards) {
            Rect rectLIZ2 = c2204291B8u2.LIZ();
            if (i == 0) {
                iCenterY2 = rectLIZ2.centerX();
            } else {
                iCenterY2 = rectLIZ2.centerY();
            }
            int iAbs = Math.abs(iCenterY2 - iCenterY);
            if (iAbs < i2) {
                c2204291B8u = c2204291B8u2;
                i2 = iAbs;
            }
        }
        return c2204291B8u;
    }

    @Override // X.C1B94
    public final C2204291B8u LIZ(OScrollStateHelper oScrollStateHelper, C1B99 c1b99, List<C2204291B8u> list, CardContextState cardContextState) {
        return C1B92.LIZ(this, oScrollStateHelper, c1b99, list, cardContextState);
    }
}
