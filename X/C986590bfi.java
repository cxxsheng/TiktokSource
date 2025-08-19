package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C986590bfi implements InterfaceC986780bg1 {
    public Fragment a;
    public LifecycleOwner b;
    public C983400baZ c;

    public boolean LIZ(C986590bfi c986590bfi, C986590bfi c986590bfi2) {
        return c986590bfi2 != null && c986590bfi == c986590bfi2;
    }

    public final String LIZLLL() {
        C983400baZ c983400baZ = this.c;
        if (c983400baZ != null) {
            Intrinsics.checkNotNull(c983400baZ, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardData");
            String strLIZ = c983400baZ.LIZ();
            if (strLIZ != null) {
                return strLIZ;
            }
        }
        return "";
    }

    public final NearbyC2CardType LIZJ() {
        C1910480zhr c1910480zhr;
        if (this instanceof C986530bfc) {
            return NearbyC2CardType.DIAMOND_SKELETON_CARD;
        }
        if (C984760bcl.LIZ(this.c)) {
            C983400baZ c983400baZ = this.c;
            if (c983400baZ != null && (c1910480zhr = c983400baZ.LIZJ) != null && c1910480zhr.LIZ() == GrouponColumn.DUAL.getValue()) {
                return NearbyC2CardType.DIAMOND_DUAL_CARD;
            }
            return NearbyC2CardType.DIAMOND_FULL_CARD;
        }
        return NearbyC2CardType.DIAMOND_FULL_CARD;
    }

    public boolean LIZIZ(C986590bfi c986590bfi, C986590bfi c986590bfi2) {
        if (c986590bfi2 == null || TextUtils.isEmpty(c986590bfi.LIZLLL()) || TextUtils.isEmpty(c986590bfi2.LIZLLL()) || !Intrinsics.areEqual(c986590bfi.LIZLLL(), c986590bfi2.LIZLLL())) {
            return false;
        }
        return true;
    }
}
