package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* renamed from: X.0ZFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900760ZFf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("enter_from", str);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("enter_from_second", str2);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("pitaya_ecom_search_stay_duration", jSONObject, "com.ss.android.ugc.aweme.discover.mob.SearchMarketingPiyatiEvent", "com.ss.android.ugc.aweme.discover.mob.SearchMarketingPiyatiEvent", "sendSearchDurationEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mob.sea93", "senseadue", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Long l, Long l2, String str, String str2) {
        long jLongValue;
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("enter_from", str);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("enter_from_second", str2);
            long jLongValue2 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put("start_time", jLongValue);
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            }
            jSONObject.put("back_time", jLongValue2);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("pitaya_ecom_search_back_appear", jSONObject, "com.ss.android.ugc.aweme.discover.mob.SearchMarketingPiyatiEvent", "com.ss.android.ugc.aweme.discover.mob.SearchMarketingPiyatiEvent", "sendBackTimeEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mob.sea93", "senbactie", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("enter_from", str);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("enter_from_second", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("search_keyword", str3);
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("tab_name", str4);
            if (str5 == null) {
                str5 = "";
            }
            jSONObject.put("search_id", str5);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("pitaya_ecom_search_load_more", jSONObject, "com.ss.android.ugc.aweme.discover.mob.SearchMarketingPiyatiEvent", "com.ss.android.ugc.aweme.discover.mob.SearchMarketingPiyatiEvent", "sendLoadMoreEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mob.sea93", "senlomore", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
