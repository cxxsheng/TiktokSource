package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980010bV6 {
    @JvmStatic
    public static CommonResourceAbility LIZ(NearbyPageType pageType, boolean z, NearbyHalfDialogManager nearbyHalfDialogManager) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        CommonResourceAbility commonResourceAbilityLIZ = CommonResourceAbility.LJIILL.LIZ(pageType, z);
        if (nearbyHalfDialogManager != null && commonResourceAbilityLIZ != null) {
            commonResourceAbilityLIZ.LIZIZ = nearbyHalfDialogManager;
        }
        return commonResourceAbilityLIZ;
    }
}
