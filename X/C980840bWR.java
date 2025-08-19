package X;

import com.bytedance.locallife.aweme.groupon.container.impl.GroupBuyPageActivity;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C980840bWR extends AbstractC989590bkY {
    @Override // X.InterfaceC989710bkk
    public int getSceneId() {
        return 1;
    }

    @Override // X.AbstractC989590bkY
    public final boolean LIZJ() {
        boolean zLIZJ;
        if (this.LIZJ) {
            NearbyPageType pageType = this.LIZ.getPageType();
            Intrinsics.checkNotNullParameter(pageType, "<this>");
            if (C980460bVp.LIZ[pageType.ordinal()] == 1) {
                zLIZJ = ActivityStack.getTopActivity() instanceof GroupBuyPageActivity;
            } else {
                zLIZJ = C980830bWQ.LIZJ(pageType);
            }
            if (zLIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C980840bWR(InterfaceC973680bKt nearbyContext) {
        super(nearbyContext);
        Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
    }

    public final void LJ(C989680bkh refresh) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Integer numLIZIZ = refresh.LIZJ.LIZIZ();
        if (numLIZIZ != null) {
            if (numLIZIZ.intValue() == 1) {
                C1002590c5W.LIZ(this.LIZ.getPageType()).post(new C975900bOT(refresh));
                return;
            }
            if (numLIZIZ.intValue() == 3) {
                Integer numLIZJ2 = refresh.LIZJ.LIZJ();
                if (numLIZJ2 == null) {
                    return;
                }
                numLIZJ2.intValue();
                C1002590c5W.LIZ(this.LIZ.getPageType()).post(new C975900bOT(refresh));
                return;
            }
            if (numLIZIZ.intValue() != 2 || (numLIZJ = refresh.LIZJ.LIZJ()) == null) {
                return;
            }
            numLIZJ.intValue();
            C1002590c5W.LIZ(this.LIZ.getPageType()).post(new C975900bOT(refresh));
        }
    }
}
