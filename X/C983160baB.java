package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983160baB {
    public static void LIZ(int i, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (NearbyC2Search.y != -1 && i - NearbyC2Search.z >= NearbyC2Search.y && pageType != NearbyPageType.TAB_NEARBY) {
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.SCROLL_X_ITEM, null, null, null, null, false, null, 0, 508), pageType);
            NearbyC2Search.z = i;
        }
    }
}
