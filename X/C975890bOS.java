package X;

import android.text.TextUtils;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975890bOS {
    public static HashMap LIZ(InterfaceC973680bKt nearbyC2Context, List list, Map map, int i) {
        String strLJIIL;
        String str;
        int i2;
        int tabId;
        List<Integer> listEmptyList;
        String strLIZ;
        String name;
        String strLIZ2;
        String strLIZ3 = null;
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        NearbyPageType pageType = nearbyC2Context.getPageType();
        HashMap map2 = new HashMap();
        C979700bUb c979700bUbLJIIJJI = C989900bl3.LJIIJJI(pageType);
        if (TextUtils.isEmpty(C1006140cBF.LJIIL(pageType))) {
            strLJIIL = C1006140cBF.LIZLLL(pageType);
        } else {
            strLJIIL = C1006140cBF.LJIIL(pageType);
        }
        String str2 = "";
        if (c979700bUbLJIIJJI != null) {
            strLIZ3 = c979700bUbLJIIJJI.LIZ("city", strLJIIL);
        }
        Intrinsics.checkNotNullParameter(strLJIIL, "default");
        if (strLIZ3 != null) {
            strLJIIL = strLIZ3;
        }
        map2.put("city_code", strLJIIL);
        C973970bLM c973970bLM = C973960bLL.LIZ;
        map2.put("location_permission", Boolean.valueOf(C990220blZ.LIZ()));
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(pageType);
        if (cityBeanLJIIJ == null || (str = cityBeanLJIIJ.roamCityCode) == null) {
            str = "";
        }
        if (c979700bUbLJIIJJI != null && (strLIZ2 = c979700bUbLJIIJJI.LIZ("roam_city_code", str)) != null) {
            str = strLIZ2;
        }
        if (cityBeanLJIIJ != null && (name = cityBeanLJIIJ.getName()) != null) {
            str2 = name;
        }
        map2.put("roam_city_code", str);
        if (c979700bUbLJIIJJI != null && (strLIZ = c979700bUbLJIIJJI.LIZ("roam_city_name", str2)) != null) {
            str2 = strLIZ;
        }
        map2.put("roam_city_name", str2);
        if (cityBeanLJIIJ == null) {
            i2 = 0;
        } else if (cityBeanLJIIJ.isL3) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        map2.put("roam_to_level", Integer.valueOf(i2));
        map2.put("district_code", C1006140cBF.LJIILL(pageType));
        InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(nearbyC2Context.getLifecycleOwner());
        if (interfaceC975880bORLIZ != null) {
            tabId = interfaceC975880bORLIZ.HC0();
        } else {
            tabId = FeedTab.RECOMMEND.getTabId();
        }
        map2.put("feed_tab_id", Integer.valueOf(tabId));
        if (interfaceC975880bORLIZ == null || (listEmptyList = interfaceC975880bORLIZ.IX0()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        HashMap map3 = new HashMap();
        map3.put("current_tab_ids", listEmptyList);
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        map3.put("refresh_tab_ids", list);
        map2.put("refresh_node_info", C021S.LJIIIIZZ(map3));
        map2.put("refresh_scene", "refresh_categorical_tab");
        if (map == null) {
            map = new HashMap();
        }
        map2.putAll(map);
        return map2;
    }
}
