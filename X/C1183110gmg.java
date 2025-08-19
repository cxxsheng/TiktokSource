package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183110gmg {
    public static long LIZIZ;
    public static final C1183110gmg LIZ = new C1183110gmg();
    public static final C1183130gmi LIZJ = new C1183130gmi();

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SearchLoadMoreResultShowEventTracker_<clinit>_mainHandler");
    }

    public static C1183120gmh LIZLLL(SearchResultParam searchResultParam) {
        if (searchResultParam != null) {
            C1183120gmh c1183120gmhLIZ = LIZJ.LIZ(searchResultParam);
            if (c1183120gmhLIZ == null) {
                return C1183140gmj.LIZ;
            }
            return c1183120gmhLIZ;
        }
        return C1183140gmj.LIZ;
    }

    public final void LIZIZ(SearchResultParam searchResultParam) {
        C1183120gmh c1183120gmhLIZLLL = LIZLLL(searchResultParam);
        c1183120gmhLIZLLL.getClass();
        if (!Intrinsics.areEqual(c1183120gmhLIZLLL, C1183140gmj.LIZ) && c1183120gmhLIZLLL.LJ == 0) {
            c1183120gmhLIZLLL.LJ = System.currentTimeMillis();
        }
    }

    public final void LJFF(SearchResultParam searchResultParam) {
        C1183120gmh c1183120gmhLIZLLL = LIZLLL(searchResultParam);
        c1183120gmhLIZLLL.getClass();
        if (!Intrinsics.areEqual(c1183120gmhLIZLLL, C1183140gmj.LIZ)) {
            c1183120gmhLIZLLL.LIZLLL = System.currentTimeMillis();
        }
    }

    public final void LIZ(int i, final SearchResultParam searchResultParam) {
        final C1183120gmh c1183120gmhLIZ;
        if (searchResultParam != null && (c1183120gmhLIZ = LIZJ.LIZ(searchResultParam)) != null && c1183120gmhLIZ.LIZIZ != 0) {
            c1183120gmhLIZ.LJFF(i);
            c1183120gmhLIZ.LJ();
            c1183120gmhLIZ.LJI();
            c1183120gmhLIZ.LJIIIIZZ();
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                LIZJ(c1183120gmhLIZ, searchResultParam);
            } else {
                C1182980gmT.LJFF.post(new Runnable() { // from class: X.0gmk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1183110gmg c1183110gmg = C1183110gmg.LIZ;
                        C1183110gmg.LIZJ(c1183120gmhLIZ, searchResultParam);
                    }
                });
            }
        }
    }

    public static void LIZJ(C1183120gmh c1183120gmh, SearchResultParam searchResultParam) {
        String string;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1183120gmh.getClass();
                c1183120gmh.LJFF = (int) (jCurrentTimeMillis - c1183120gmh.LIZIZ);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("total_duration", c1183120gmh.LJFF);
                jSONObject.put("status", c1183120gmh.LJIIJJI);
                jSONObject.put("network_duration", c1183120gmh.LJI);
                jSONObject.put("draw_duration", c1183120gmh.LJII);
                jSONObject.put("loading_duration", c1183120gmh.LJIIIIZZ);
                jSONObject.put("total_card_num", c1183120gmh.LJIIIZ);
                jSONObject.put("load_more_count", c1183120gmh.LJIILL);
                jSONObject.put("from_pitaya", c1183120gmh.LJIILJJIL);
                jSONObject.put("search_id", c1183120gmh.LJIIJ);
                jSONObject.put("request_status", c1183120gmh.LJIIL);
                NetworkUtils.NetworkType networkType = c1183120gmh.LJIILLIIL;
                String string2 = null;
                if (networkType != null) {
                    string = networkType.toString();
                } else {
                    string = null;
                }
                jSONObject.put("network", string);
                ConnectionQuality connectionQuality = c1183120gmh.LJIIZILJ;
                if (connectionQuality != null) {
                    string2 = connectionQuality.toString();
                }
                jSONObject.put("band_width_quality", string2);
                jSONObject.put("from_commodity_center", c1183120gmh.LJIILIIL);
                jSONObject.put("tab_label_name", c1183120gmh.LJIJI);
                jSONObject.put("tabType", c1183120gmh.LJIJ);
                jSONObject.put("keyword", searchResultParam.getKeyword());
                jSONObject.put("is_fullscreen", C697600RHv.LIZ);
                for (Map.Entry entry : ((LinkedHashMap) c1183120gmh.LJIJJ).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_trigger_loadmore_monitor", jSONObject, "com.ss.android.ugc.aweme.discover.metrics.SearchLoadMoreResultShowEventTracker", "com.ss.android.ugc.aweme.discover.metrics.SearchLoadMoreResultShowEventTracker", "performEnd", "(Lcom/ss/android/ugc/aweme/discover/metrics/SearchLoadMoreResultShowEvent;Lcom/ss/android/ugc/aweme/search/model/SearchResultParam;)V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.met2.sea268", "per1end", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            LIZJ.LIZIZ(searchResultParam);
        }
    }

    public static C1183120gmh LJ(SearchResultParam searchResultParam, int i, String labelName, Boolean bool, Integer num) {
        int iIntValue;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        if (searchResultParam == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - LIZIZ;
        LIZIZ = jCurrentTimeMillis;
        if (j < 1000) {
            return null;
        }
        SearchResultParam searchResultParamCopy = searchResultParam.copy();
        Intrinsics.checkNotNullExpressionValue(searchResultParamCopy, "copy(...)");
        C1183120gmh c1183120gmh = new C1183120gmh(searchResultParamCopy);
        c1183120gmh.LIZIZ = jCurrentTimeMillis;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 10;
        }
        c1183120gmh.LJIILL = iIntValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c1183120gmh.LJIILJJIL = zBooleanValue;
        if (i == C1165780gKj.LIZLLL) {
            c1183120gmh.LJIJ = 2;
        } else if (i == C1165780gKj.LIZJ) {
            c1183120gmh.LJIJ = 1;
        } else if (i == C1165780gKj.LJ) {
            c1183120gmh.LJIJ = 3;
        } else if (i == C1165780gKj.LJFF) {
            c1183120gmh.LJIJ = 4;
        } else if (i == C1165780gKj.LJI) {
            c1183120gmh.LJIJ = 5;
        } else if (i == C1165780gKj.LIZIZ) {
            c1183120gmh.LJIJ = 0;
        } else if (i == C1165780gKj.LJII) {
            c1183120gmh.LJIJ = 6;
        } else if (i == C1165780gKj.LJIIIIZZ) {
            c1183120gmh.LJIJ = 7;
        } else if (i == C1165780gKj.LJIIIZ) {
            c1183120gmh.LJIJ = 8;
        }
        c1183120gmh.LIZ.setIndex(i);
        c1183120gmh.LJIJI = labelName;
        c1183120gmh.LJIILIIL = C1168140gOX.LIZLLL(searchResultParam.getSearchEnterParam()) ? 1 : 0;
        c1183120gmh.LJIILLIIL = NetworkStateManager.getInstance().getNetworkType();
        c1183120gmh.LJIIZILJ = C120C.LIZ.LIZIZ();
        C1183130gmi c1183130gmi = LIZJ;
        c1183130gmi.getClass();
        if (C1183140gmj.LIZ(searchResultParamCopy)) {
            String strLIZIZ = C1183140gmj.LIZIZ(searchResultParamCopy);
            Map<String, C1183120gmh> linkedHashMap = (Map) ((LinkedHashMap) c1183130gmi.LIZIZ).get(strLIZIZ);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
                c1183130gmi.LIZIZ.put(strLIZIZ, linkedHashMap);
            }
            String keyword = searchResultParamCopy.getKeyword();
            if (keyword == null) {
                keyword = "";
            }
            linkedHashMap.put(keyword, c1183120gmh);
            if (!C1183140gmj.LIZ(c1183120gmh.LIZ)) {
                SearchResultParam searchResultParam2 = c1183120gmh.LIZ;
                Intrinsics.checkNotNullParameter(searchResultParam2, "<this>");
                searchResultParam2.activityCode = searchResultParamCopy.activityCode;
                searchResultParam2.tabName = searchResultParamCopy.tabName;
            }
            c1183130gmi.LIZ = c1183120gmh;
        }
        return c1183120gmh;
    }
}
