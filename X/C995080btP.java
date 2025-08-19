package X;

import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondLynxCard;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995080btP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(NearbySettingResponse nearbySettingResponse) {
        List<NearbyDiamondLynxCard> list;
        String str;
        NearbyPageType pageType = NearbyPageType.TAB_NEARBY;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C20741315zE.LIZ(pageType)) {
            if (nearbySettingResponse != null && (str = nearbySettingResponse.diamondDsl) != null && str.length() != 0) {
                return true;
            }
        } else {
            if (nearbySettingResponse == null || (list = nearbySettingResponse.mLynxDiamonds) == null || list.isEmpty()) {
                return false;
            }
            return true;
        }
        return false;
    }
}
