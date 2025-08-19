package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbySelectCityHistory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981520bXX {
    public static final int LIZ;
    public static final Gson LIZIZ;

    static {
        int i;
        if (C0X27.LIZ) {
            i = 6;
        } else {
            i = 5;
        }
        LIZ = i;
        LIZIZ = new Gson();
    }

    @JvmStatic
    public static final List<NearbySelectCityHistory> LIZJ(NearbyPageType pageType) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        String string = C1006140cBF.LJIIZILJ(pageType).getString("user_select_city_history_list", null);
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (List) LIZIZ.fromJson(string, new TypeToken<List<? extends NearbySelectCityHistory>>() { // from class: X.0bXY
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.nea9", "gusselcihisli", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final NearbySelectCityHistory LIZ(String str, List list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                NearbySelectCityHistory nearbySelectCityHistory = (NearbySelectCityHistory) it.next();
                if (Intrinsics.areEqual(str, nearbySelectCityHistory.getUid())) {
                    return nearbySelectCityHistory;
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LIZIZ(NearbyPageType pageType, List list) {
        boolean z;
        String curUserId;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((list != null || (list = LIZJ(pageType)) != null) && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (AccountProxyService.get().userService().isLogin()) {
            curUserId = AccountProxyService.get().userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        } else {
            curUserId = "no_user";
        }
        NearbySelectCityHistory nearbySelectCityHistoryLIZ = LIZ(curUserId, list);
        if (nearbySelectCityHistoryLIZ == null) {
            return null;
        }
        return nearbySelectCityHistoryLIZ.getHistory();
    }

    @JvmStatic
    public static final void LIZLLL(NearbyCities.CityBean city, NearbyPageType pageType) {
        List list;
        String cities;
        String curUserId;
        boolean z;
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        List<NearbySelectCityHistory> listLIZJ = LIZJ(pageType);
        String json = null;
        try {
            list = (List) LIZIZ.fromJson(LIZIZ(pageType, listLIZJ), new TypeToken<List<? extends NearbyCities.CityBean>>() { // from class: X.0bKb
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.nea9", "seci", "java/lang/Exception", ProfileManager.VERSION);
            list = null;
        }
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NearbyCities.CityBean cityBean = (NearbyCities.CityBean) it.next();
                if (TextUtils.equals(cityBean.getCode(), city.getCode())) {
                    list.remove(cityBean);
                    break;
                }
            }
            list.add(0, city);
            int size = list.size();
            int i = LIZ;
            if (size > i) {
                cities = GsonProtectorUtils.toJson(LIZIZ, list.subList(0, i));
            } else {
                cities = GsonProtectorUtils.toJson(LIZIZ, list);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(city);
            cities = GsonProtectorUtils.toJson(LIZIZ, arrayList);
        }
        Intrinsics.checkNotNull(cities);
        Intrinsics.checkNotNullParameter(cities, "cities");
        if (listLIZJ == null) {
            listLIZJ = LIZJ(pageType);
        }
        if (AccountProxyService.get().userService().isLogin()) {
            curUserId = AccountProxyService.get().userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        } else {
            curUserId = "no_user";
        }
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new NearbySelectCityHistory(curUserId, cities));
            try {
                json = LIZIZ.toJson(arrayList2);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bas2.sel1.nea9", "saselcihis", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            NearbySelectCityHistory nearbySelectCityHistoryLIZ = LIZ(curUserId, listLIZJ);
            if (nearbySelectCityHistoryLIZ != null) {
                listLIZJ.remove(nearbySelectCityHistoryLIZ);
            }
            listLIZJ.add(0, new NearbySelectCityHistory(curUserId, cities));
            if (listLIZJ.size() > 3) {
                try {
                    json = LIZIZ.toJson(listLIZJ.subList(0, 3));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bas2.sel1.nea9", "saselcihis", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                try {
                    json = LIZIZ.toJson(listLIZJ);
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bas2.sel1.nea9", "saselcihis", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        C1006140cBF.LJIIZILJ(pageType).storeString("user_select_city_history_list", json);
    }
}
