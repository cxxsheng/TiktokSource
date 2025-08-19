package X;

import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuItemType;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001630c3y {
    public static final /* synthetic */ int LIZIZ = 0;
    public final NearbyPageType LIZ;

    public final HashMap<String, String> LIZIZ() {
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.LIZ);
        if (nearbyMobCommonManagerLIZ != null) {
            return nearbyMobCommonManagerLIZ.LJ();
        }
        return new HashMap<>();
    }

    public C1001630c3y(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public static String LIZ(NearbyFeedStyle nearbyFeedStyle) {
        int i;
        if (nearbyFeedStyle == null || (i = C1003060c6H.LIZIZ[nearbyFeedStyle.ordinal()]) == 1) {
            return "full_type";
        }
        if (i == 2) {
            return "dual_type";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LIZJ(C1003050c6G itemBean) {
        String name;
        Intrinsics.checkNotNullParameter(itemBean, "itemBean");
        C1007470cDO c1007470cDO = new C1007470cDO();
        HashMap map = new HashMap();
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType = itemBean.LIZ;
        int[] iArr = C1003060c6H.LIZ;
        int i = iArr[nearbyTabPopupMenuItemType.ordinal()];
        NearbyFeedStyle nearbyFeedStyleOpposite = null;
        String str = "";
        if (i != 1) {
            if (i == 2 || i == 3) {
                String strLJII = NearbyC2CardMobUtils.LJII(this.LIZ);
                if (strLJII == null) {
                    strLJII = "";
                }
                map.put("from_city_name", strLJII);
                NearbyCities.CityBean cityBean = itemBean.LIZLLL;
                if (cityBean == null || ((name = cityBean.cityName) == null && (name = cityBean.getName()) == null)) {
                    name = "";
                }
                map.put("to_city_name", name);
            }
        } else {
            NearbyFeedStyle nearbyFeedStyle = itemBean.LIZJ;
            if (nearbyFeedStyle != null) {
                nearbyFeedStyleOpposite = nearbyFeedStyle.opposite();
            }
            map.put("from_type", LIZ(nearbyFeedStyleOpposite));
            map.put("to_type", LIZ(itemBean.LIZJ));
        }
        int i2 = iArr[itemBean.LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        str = "total_city";
                    }
                } else {
                    str = "history_or_hot_city";
                }
            } else {
                str = "current_location_city";
            }
        } else {
            NearbyFeedStyle nearbyFeedStyle2 = itemBean.LIZJ;
            if (nearbyFeedStyle2 != null && nearbyFeedStyle2.isFull()) {
                str = "full";
            } else {
                str = "life_dual";
            }
        }
        map.put("click_position", str);
        c1007470cDO.LJ(map);
        c1007470cDO.LJ(LIZIZ());
        Map<String, String> map2 = c1007470cDO.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C1002310c54.LIZJ("homepage_fresh_changepanel_click", map2);
    }
}
