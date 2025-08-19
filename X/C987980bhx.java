package X;

import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.ButtonPosition;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987980bhx {
    public final NearbyPageType LIZ;
    public final HashMap<String, Boolean> LIZIZ;

    public C987980bhx(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZIZ(ButtonPosition buttonPosition) {
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        Boolean bool = this.LIZIZ.get(buttonPosition.getMobStr());
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.LIZIZ.put(buttonPosition.getMobStr(), bool2);
        C1007470cDO c1007470cDO = new C1007470cDO();
        c1007470cDO.LJ(LIZ(buttonPosition));
        Map<String, String> map = c1007470cDO.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C1002310c54.LIZJ("fresh_type_switch_show", map);
    }

    public final HashMap<String, String> LIZ(ButtonPosition buttonPosition) {
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(buttonPosition, "buttonPosition");
        HashMap<String, String> map = new HashMap<>();
        String strLJII = NearbyC2CardMobUtils.LJII(this.LIZ);
        if (strLJII == null) {
            strLJII = "";
        }
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.LIZ);
        if (nearbyMobCommonManagerLIZ != null) {
            mapEmptyMap = nearbyMobCommonManagerLIZ.LIZLLL("");
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.put("enter_from", "homepage_fresh");
        map.put("life_homepage_fresh_type", "life_dual");
        map.put("to_type", "full");
        map.put("current_location_city", strLJII);
        map.put("has_red_dot", "0");
        map.put("show_position", buttonPosition.getMobStr());
        map.putAll(mapEmptyMap);
        return map;
    }
}
