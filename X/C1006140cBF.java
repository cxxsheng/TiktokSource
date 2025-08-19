package X;

import O.O;
import Y.AConsumerS278S0200000_23;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0cBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006140cBF {
    public static volatile NearbyCities.CityBean LIZ;
    public static final Object LIZIZ = new Object();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static volatile NearbyCities.CityBean LIZLLL = null;
    public static final Object LJ = new Object();
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);
    public static volatile NearbyCities.CityBean LJI = null;
    public static final Object LJII = new Object();
    public static final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public static volatile NearbyCities.CityBean LJIIIZ = null;
    public static final Object LJIIJ = new Object();
    public static final AtomicBoolean LJIIJJI = new AtomicBoolean(false);
    public static volatile NearbyCities.CityBean LJIIL = null;
    public static final Object LJIILIIL = new Object();
    public static final AtomicBoolean LJIILJJIL = new AtomicBoolean(false);
    public static volatile NearbyCities.CityBean LJIILL = null;
    public static final Object LJIILLIIL = new Object();
    public static final AtomicBoolean LJIIZILJ = new AtomicBoolean(false);

    public static NearbyCities.CityBean LIZ() {
        return LIZIZ(NearbyPageType.TAB_NEARBY);
    }

    public static String LIZJ() {
        return LIZLLL(NearbyPageType.TAB_NEARBY);
    }

    public static String LJI() {
        return LJII(NearbyPageType.TAB_NEARBY);
    }

    public static NearbyCities.CityBean LJIIIZ() {
        return LJIIJ(NearbyPageType.TAB_NEARBY);
    }

    public static String LJIIJJI() {
        return LJIIL(NearbyPageType.TAB_NEARBY);
    }

    public static String LJIILJJIL() {
        NearbyCities.CityBean cityBeanLJIILIIL;
        String name;
        try {
            cityBeanLJIILIIL = LJIILIIL(NearbyPageType.TAB_NEARBY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gselcina", "java/lang/Exception", ProfileManager.VERSION);
            cityBeanLJIILIIL = null;
        }
        if (cityBeanLJIILIIL == null || (name = cityBeanLJIILIIL.getName()) == null) {
            return "";
        }
        return name;
    }

    public static String LJFF() {
        NearbyCities.CityBean cityBeanLJ;
        String name;
        try {
            cityBeanLJ = LJ(NearbyPageType.TAB_NEARBY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gcucina", "java/lang/Exception", ProfileManager.VERSION);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("poi_class_code", "");
            eventJsonBuilderNewBuilder.addValuePair("err_msg", O.C("getCurrentCityCode:", e.getMessage()));
            LJIJ(eventJsonBuilderNewBuilder.build());
            cityBeanLJ = null;
        }
        if (cityBeanLJ == null || (name = cityBeanLJ.getName()) == null) {
            return "";
        }
        return name;
    }

    public static boolean LJIILLIIL() {
        if (!SimpleLocationHelper.isLocationPermissionsGranted()) {
            return false;
        }
        String strLIZJ = LIZJ();
        if (TextUtils.isEmpty(strLIZJ)) {
            return false;
        }
        String strLJIIJJI = LJIIJJI();
        if (TextUtils.isEmpty(strLJIIJJI)) {
            return true;
        }
        return TextUtils.equals(strLJIIJJI, strLIZJ);
    }

    public static void LJIJ(JSONObject jSONObject) {
        C1271630j5S.monitorCommonLog("poi_log", "poi_city", jSONObject);
    }

    public static void LJIJI(NearbyCities.CityBean cityBean) {
        LJIJJ(cityBean, NearbyPageType.TAB_NEARBY);
    }

    public static void LJIJJLI(NearbyCities.CityBean cityBean) {
        LJIL(cityBean, NearbyPageType.TAB_NEARBY);
    }

    public static String LJII(NearbyPageType nearbyPageType) {
        String strLJIIL = LJIIL(nearbyPageType);
        if (TextUtils.isEmpty(strLJIIL)) {
            return LIZLLL(nearbyPageType);
        }
        return strLJIIL;
    }

    public static String LJIILL(NearbyPageType nearbyPageType) {
        NearbyCities.CityBean cityBeanLJIILIIL;
        String districtCode;
        try {
            cityBeanLJIILIIL = LJIILIIL(nearbyPageType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gseldis24cod", "java/lang/Exception", ProfileManager.VERSION);
            cityBeanLJIILIIL = null;
        }
        if (cityBeanLJIILIIL == null || (districtCode = cityBeanLJIILIIL.getDistrictCode()) == null) {
            return "";
        }
        return districtCode;
    }

    public static Keva LJIIZILJ(NearbyPageType nearbyPageType) {
        if (nearbyPageType == NearbyPageType.PAGE_GROUP_BUY) {
            return Keva.getRepo("SelectOldCities_page");
        }
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            return Keva.getRepo("SelectOldCities_tab");
        }
        return Keva.getRepo("SelectOldCities");
    }

    public static NearbyCities.CityBean LIZIZ(NearbyPageType nearbyPageType) {
        try {
            return LJ(nearbyPageType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gcuci", "java/lang/Exception", ProfileManager.VERSION);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("poi_class_code", "");
            eventJsonBuilderNewBuilder.addValuePair("err_msg", O.C("getCurrentCity:", e.getMessage()));
            LJIJ(eventJsonBuilderNewBuilder.build());
            return null;
        }
    }

    public static String LIZLLL(NearbyPageType nearbyPageType) {
        NearbyCities.CityBean cityBeanLJ;
        String code;
        try {
            cityBeanLJ = LJ(nearbyPageType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gcucicod", "java/lang/Exception", ProfileManager.VERSION);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("poi_class_code", "");
            eventJsonBuilderNewBuilder.addValuePair("err_msg", O.C("getCurrentCityCode:", e.getMessage()));
            LJIJ(eventJsonBuilderNewBuilder.build());
            cityBeanLJ = null;
        }
        if (cityBeanLJ == null || (code = cityBeanLJ.getCode()) == null) {
            return "";
        }
        return code;
    }

    public static NearbyCities.CityBean LJIIJ(NearbyPageType nearbyPageType) {
        try {
            return LJIILIIL(nearbyPageType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gselci", "java/lang/Exception", ProfileManager.VERSION);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("poi_class_code", "");
            eventJsonBuilderNewBuilder.addValuePair("err_msg", O.C("getSelectCity:", e.getMessage()));
            LJIJ(eventJsonBuilderNewBuilder.build());
            return null;
        }
    }

    public static String LJIIL(NearbyPageType nearbyPageType) {
        NearbyCities.CityBean cityBeanLJIILIIL;
        String code;
        try {
            cityBeanLJIILIIL = LJIILIIL(nearbyPageType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gselcicod", "java/lang/Exception", ProfileManager.VERSION);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("poi_class_code", "");
            eventJsonBuilderNewBuilder.addValuePair("err_msg", O.C("getSelectCityCode:", e.getMessage()));
            LJIJ(eventJsonBuilderNewBuilder.build());
            cityBeanLJIILIIL = null;
        }
        if (cityBeanLJIILIIL == null || (code = cityBeanLJIILIIL.getCode()) == null) {
            return "";
        }
        return code;
    }

    public static NearbyCities.CityBean LJ(NearbyPageType nearbyPageType) {
        Object obj;
        AtomicBoolean atomicBoolean;
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        if (nearbyPageType == nearbyPageType2) {
            obj = LJIILIIL;
        } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            obj = LJIILLIIL;
        } else {
            obj = LJIIJ;
        }
        synchronized (obj) {
            if (nearbyPageType == nearbyPageType2) {
                atomicBoolean = LJIILJJIL;
            } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                atomicBoolean = LJIIZILJ;
            } else {
                atomicBoolean = LJIIJJI;
            }
            if (atomicBoolean.compareAndSet(false, true)) {
                try {
                    NearbyCities.CityBean cityBean = (NearbyCities.CityBean) GsonUtil.fromJson(LJIIZILJ(nearbyPageType).getString("current_city", ""), NearbyCities.CityBean.class);
                    if (nearbyPageType == nearbyPageType2) {
                        LJIIL = cityBean;
                    } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                        LJIILL = cityBean;
                    } else {
                        LJIIIZ = cityBean;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gcuciint1", "java/lang/Exception", ProfileManager.VERSION);
                    throw e;
                }
            }
        }
        if (nearbyPageType == nearbyPageType2) {
            return LJIIL;
        }
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            return LJIILL;
        }
        return LJIIIZ;
    }

    public static String LJIIIIZZ(NearbyPageType nearbyPageType) {
        String districtCode;
        NearbyCities.CityBean cityBeanLJIILIIL = null;
        if (TextUtils.isEmpty(LJIIL(nearbyPageType))) {
            try {
                cityBeanLJIILIIL = LJ(nearbyPageType);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "getCurrentDistrictCodeWitBackUp", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (cityBeanLJIILIIL != null) {
                districtCode = cityBeanLJIILIIL.getDistrictCode();
                String adCode = cityBeanLJIILIIL.getAdCode();
                if (districtCode == null) {
                    if (adCode != null) {
                        return adCode;
                    }
                }
                return districtCode;
            }
            return "";
        }
        try {
            cityBeanLJIILIIL = LJIILIIL(nearbyPageType);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.cit", "getSelectDistrictCodeWitBackUp", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (cityBeanLJIILIIL != null) {
            districtCode = cityBeanLJIILIIL.getDistrictCode();
            String adCode2 = cityBeanLJIILIIL.getAdCode();
            if (districtCode == null) {
                if (adCode2 != null) {
                    return adCode2;
                }
            }
            return districtCode;
        }
        return "";
    }

    public static NearbyCities.CityBean LJIILIIL(NearbyPageType nearbyPageType) {
        Object obj;
        AtomicBoolean atomicBoolean;
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        if (nearbyPageType == nearbyPageType2) {
            obj = LJ;
        } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            obj = LJII;
        } else {
            obj = LIZIZ;
        }
        synchronized (obj) {
            if (nearbyPageType == nearbyPageType2) {
                atomicBoolean = LJFF;
            } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                atomicBoolean = LJIIIIZZ;
            } else {
                atomicBoolean = LIZJ;
            }
            if (atomicBoolean.compareAndSet(false, true)) {
                try {
                    NearbyCities.CityBean cityBean = (NearbyCities.CityBean) GsonUtil.fromJson(LJIIZILJ(nearbyPageType).getString("select_city", ""), NearbyCities.CityBean.class);
                    if (nearbyPageType == nearbyPageType2) {
                        LIZLLL = cityBean;
                    } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                        LJI = cityBean;
                    } else {
                        LIZ = cityBean;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cit", "gselciint1", "java/lang/Exception", ProfileManager.VERSION);
                    throw e;
                }
            }
        }
        if (nearbyPageType == nearbyPageType2) {
            return LIZLLL;
        }
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            return LJI;
        }
        return LIZ;
    }

    public static void LJIJJ(NearbyCities.CityBean cityBean, NearbyPageType nearbyPageType) {
        Object obj;
        AtomicBoolean atomicBoolean;
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        if (nearbyPageType == nearbyPageType2) {
            obj = LJIILIIL;
        } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            obj = LJIILLIIL;
        } else {
            obj = LJIIJ;
        }
        synchronized (obj) {
            if (nearbyPageType == nearbyPageType2) {
                LJIIL = cityBean;
            } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                LJIILL = cityBean;
            } else {
                LJIIIZ = cityBean;
            }
            if (nearbyPageType != nearbyPageType2) {
                if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                    atomicBoolean = LJIIZILJ;
                } else {
                    atomicBoolean = LJIIJJI;
                }
            } else {
                atomicBoolean = LJIILJJIL;
            }
            atomicBoolean.compareAndSet(false, true);
        }
        Observable.just("").subscribeOn(Schedulers.io()).subscribe(new AConsumerS278S0200000_23(cityBean, nearbyPageType, 0));
    }

    public static void LJIL(NearbyCities.CityBean cityBean, NearbyPageType nearbyPageType) {
        Object obj;
        AtomicBoolean atomicBoolean;
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        if (nearbyPageType == nearbyPageType2) {
            obj = LJ;
        } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            obj = LJII;
        } else {
            obj = LIZIZ;
        }
        synchronized (obj) {
            if (nearbyPageType == nearbyPageType2) {
                LIZLLL = cityBean;
            } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                LJI = cityBean;
            } else {
                LIZ = cityBean;
            }
            if (nearbyPageType != nearbyPageType2) {
                if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                    atomicBoolean = LJIIIIZZ;
                } else {
                    atomicBoolean = LIZJ;
                }
            } else {
                atomicBoolean = LJFF;
            }
            atomicBoolean.compareAndSet(false, true);
        }
        Observable.just("").subscribeOn(Schedulers.io()).subscribe(new AConsumerS278S0200000_23(cityBean, nearbyPageType, 1));
    }
}
