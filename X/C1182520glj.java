package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0glj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182520glj {
    public static long LIZIZ;
    public static final TransmitHandler LIZLLL;
    public static final C1182520glj LIZ = new C1182520glj();
    public static final C1182570glo LIZJ = new C1182570glo();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECSearchLoadMoreResultShowEventTracker_<clinit>_mainHandler");
        LIZLLL = transmitHandler;
    }

    public static C1182510gli LIZJ(SearchResultParam searchResultParam) {
        if (searchResultParam != null) {
            C1182510gli c1182510gliLIZ = LIZJ.LIZ(searchResultParam);
            if (c1182510gliLIZ == null) {
                return C1182600glr.LIZ;
            }
            return c1182510gliLIZ;
        }
        return C1182600glr.LIZ;
    }

    public final void LIZ(int i, final SearchResultParam searchResultParam) {
        final C1182510gli c1182510gliLIZ;
        if (searchResultParam != null && (c1182510gliLIZ = LIZJ.LIZ(searchResultParam)) != null && c1182510gliLIZ.LIZIZ != 0) {
            if (!Intrinsics.areEqual(c1182510gliLIZ, C1182600glr.LIZ)) {
                c1182510gliLIZ.LJIIL = i;
            }
            c1182510gliLIZ.LIZLLL();
            c1182510gliLIZ.LJ();
            c1182510gliLIZ.LJFF();
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                LIZIZ(c1182510gliLIZ, searchResultParam);
            } else {
                LIZLLL.post(new Runnable() { // from class: X.0glx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1182520glj c1182520glj = C1182520glj.LIZ;
                        C1182520glj.LIZIZ(c1182510gliLIZ, searchResultParam);
                    }
                });
            }
        }
    }

    public static void LIZIZ(C1182510gli c1182510gli, SearchResultParam searchResultParam) {
        String string;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1182510gli.getClass();
                c1182510gli.LJFF = (int) (jCurrentTimeMillis - c1182510gli.LIZIZ);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("total_duration", c1182510gli.LJFF);
                jSONObject.put("status", c1182510gli.LJIIL);
                jSONObject.put("network_duration", c1182510gli.LJI);
                jSONObject.put("draw_duration", c1182510gli.LJII);
                jSONObject.put("loading_duration", c1182510gli.LJIIIIZZ);
                jSONObject.put("request_status", c1182510gli.LJIILIIL);
                jSONObject.put("from_pitaya", c1182510gli.LJIJ);
                jSONObject.put("load_more_count", c1182510gli.LJIIJ);
                jSONObject.put("total_card_num", c1182510gli.LJIIIZ);
                jSONObject.put("search_id", c1182510gli.LJIIJJI);
                NetworkUtils.NetworkType networkType = c1182510gli.LJIILJJIL;
                String string2 = null;
                if (networkType != null) {
                    string = networkType.toString();
                } else {
                    string = null;
                }
                jSONObject.put("network", string);
                ConnectionQuality connectionQuality = c1182510gli.LJIILL;
                if (connectionQuality != null) {
                    string2 = connectionQuality.toString();
                }
                jSONObject.put("band_width_quality", string2);
                jSONObject.put("tab_label_name", c1182510gli.LJIILLIIL);
                jSONObject.put("keyword", searchResultParam.getKeyword());
                jSONObject.put("is_saas", 1);
                jSONObject.put("from_commodity_center", 1);
                jSONObject.put("saas_page_type", c1182510gli.LJIIZILJ);
                for (Map.Entry entry : ((LinkedHashMap) c1182510gli.LJIJI).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_trigger_loadmore_monitor", jSONObject, "com.ss.android.ugc.aweme.search.common.mob.ECSearchLoadMoreResultShowEventTracker", "com.ss.android.ugc.aweme.search.common.mob.ECSearchLoadMoreResultShowEventTracker", "performEnd", "(Lcom/ss/android/ugc/aweme/search/common/mob/ECSearchLoadMoreResultShowEvent;Lcom/ss/android/ugc/aweme/search/model/SearchResultParam;)V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mob.ecs58", "per1end", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            LIZJ.LIZIZ(searchResultParam);
        }
    }
}
