package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987290bgq {
    public static WeakReference<C993790brK> LIZ;

    public static String LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return C021S.LJIIIIZZ(LIZ(pageType));
    }

    public static Map LIZ(NearbyPageType pageType) {
        C1B2O fragment;
        View view;
        Object tag;
        C1B2O fragment2;
        View view2;
        WeakReference<C993790brK> weakReference;
        C993790brK c993790brK;
        JSONObject jSONObject;
        NearbyCities.CityBean cityBeanLJIIJ;
        String name;
        String code;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        if (pageType == nearbyPageType && ((cityBeanLJIIJ = C1006140cBF.LJIIJ(pageType)) != null || (cityBeanLJIIJ = C1006140cBF.LIZIZ(pageType)) != null)) {
            linkedHashMap2.put("homepagelife_tab_city_code", cityBeanLJIIJ.getCode());
            String str = cityBeanLJIIJ.grouponCityName;
            if (str != null && str.length() != 0) {
                name = cityBeanLJIIJ.grouponCityName;
            } else {
                name = cityBeanLJIIJ.getName();
            }
            linkedHashMap2.put("homepagelife_tab_city_name", name);
            String str2 = cityBeanLJIIJ.level;
            if (str2 == null) {
                if (cityBeanLJIIJ.isL3) {
                    str2 = "3";
                } else {
                    str2 = "2";
                }
            }
            linkedHashMap2.put("homepagelife_tab_city_level", str2);
            String str3 = cityBeanLJIIJ.l2ReCode;
            if (str3 != null && str3.length() != 0) {
                code = cityBeanLJIIJ.l2ReCode;
            } else {
                code = cityBeanLJIIJ.getCode();
            }
            linkedHashMap2.put("homepagelife_tab_l2_city_code", code);
        }
        if (pageType == nearbyPageType && (weakReference = LIZ) != null && (c993790brK = weakReference.get()) != null && (jSONObject = c993790brK.LJJJI) != null) {
            linkedHashMap2.put("notice_category", jSONObject.optString("notice_category"));
            linkedHashMap2.put("bubble_type_category", jSONObject.optString("bubble_type_category"));
            linkedHashMap2.put("scene_category", jSONObject.optString("scene_category"));
            linkedHashMap2.put("scene_category_detail", jSONObject.optString("scene_category_detail"));
        }
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType);
        if (interfaceC983780bbBLIZ != null && (fragment2 = interfaceC983780bbBLIZ.getFragment()) != null && (view2 = fragment2.getView()) != null) {
            view2.getTag(R.id.kpt);
        }
        InterfaceC983780bbB interfaceC983780bbBLIZ2 = C981170bWy.LIZ(pageType);
        if (interfaceC983780bbBLIZ2 != null && (fragment = interfaceC983780bbBLIZ2.getFragment()) != null && (view = fragment.getView()) != null && (tag = view.getTag(R.id.kpt)) != null) {
            linkedHashMap2.put("homepagelife_enter_id_new", tag.toString());
        }
        linkedHashMap.put("homepagelife_enter_info", linkedHashMap2);
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
        return linkedHashMap;
    }

    public static void LIZJ(EventMapBuilder eventMapBuilder, NearbyPageType pageType) {
        String name;
        String code;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(pageType);
            if (cityBeanLJIIJ == null && (cityBeanLJIIJ = C1006140cBF.LIZIZ(pageType)) == null) {
                return;
            }
            eventMapBuilder.appendParam("homepagelife_tab_city_code", cityBeanLJIIJ.getCode());
            String str = cityBeanLJIIJ.grouponCityName;
            if (str != null && str.length() != 0) {
                name = cityBeanLJIIJ.grouponCityName;
            } else {
                name = cityBeanLJIIJ.getName();
            }
            eventMapBuilder.appendParam("homepagelife_tab_city_name", name);
            String str2 = cityBeanLJIIJ.level;
            if (str2 == null) {
                if (cityBeanLJIIJ.isL3) {
                    str2 = "3";
                } else {
                    str2 = "2";
                }
            }
            eventMapBuilder.appendParam("homepagelife_tab_city_level", str2);
            String str3 = cityBeanLJIIJ.l2ReCode;
            if (str3 != null && str3.length() != 0) {
                code = cityBeanLJIIJ.l2ReCode;
            } else {
                code = cityBeanLJIIJ.getCode();
            }
            eventMapBuilder.appendParam("homepagelife_tab_l2_city_code", code);
        }
    }
}
