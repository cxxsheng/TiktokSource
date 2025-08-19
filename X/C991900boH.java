package X;

import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyFeedEmptyScene;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991900boH {
    public final NearbyPageType LIZ;

    public C991900boH(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZ(NearbyFeedEmptyScene scene) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return;
        }
        C1007470cDO c1007470cDO = new C1007470cDO();
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.LIZ);
        if (nearbyMobCommonManagerLIZ != null) {
            map = nearbyMobCommonManagerLIZ.LJ();
        } else {
            map = new HashMap<>();
        }
        c1007470cDO.LJ(map);
        c1007470cDO.LJFF("show_position", scene.getShowPosition());
        Map<String, String> map2 = c1007470cDO.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C1002310c54.LIZJ("fresh_empty_show", map2);
    }
}
