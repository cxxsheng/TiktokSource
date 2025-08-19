package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16GZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16GZ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewModel LIZLLL(X.C20787716Ga r19) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16GZ.LIZLLL(X.16Ga):com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewModel");
    }

    public static String LIZIZ(C20787716Ga c20787716Ga) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        try {
            PoiBundle poiBundle = c20787716Ga.LIZIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total", c20787716Ga.LJIILJJIL);
            jSONObject.put("photos_report_schema", c20787716Ga.LJIJ);
            jSONObject.put("show_upload_button", c20787716Ga.LJIILIIL);
            JSONObject jSONObject2 = new JSONObject();
            if (poiBundle == null || (str = poiBundle.poiId) == null) {
                str = "";
            }
            jSONObject2.put("poi_id", str);
            if (poiBundle == null || (str2 = poiBundle.enterId) == null) {
                str2 = "";
            }
            jSONObject2.put("poi_enter_id", str2);
            if (poiBundle == null || (str3 = poiBundle.backendType) == null) {
                str3 = "";
            }
            jSONObject2.put("poi_backend_type", str3);
            jSONObject2.put("enter_from", "pic_inner_page");
            if (poiBundle != null) {
                str4 = poiBundle.cityCode;
            } else {
                str4 = null;
            }
            if (C160M.LIZJ(str4)) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            jSONObject2.put("poi_device_samecity", str5);
            if (c20787716Ga.LJIIL == 1) {
                str6 = "album_page";
            } else {
                str6 = "poi_page";
            }
            jSONObject2.put("previous_page", str6);
            if ((poiBundle == null || (str7 = poiBundle.enterId) == null) && (str7 = c20787716Ga.LIZ) == null) {
                str7 = "";
            }
            jSONObject2.put("poi_bundle_key", str7);
            String str10 = c20787716Ga.LJIIJJI.get("tab_name");
            if (str10 == null) {
                str10 = "";
            }
            jSONObject2.put("tab_name", str10);
            String str11 = c20787716Ga.LJIIJJI.get("tab_order");
            if (str11 == null) {
                str11 = "";
            }
            jSONObject2.put("tab_order", str11);
            if (poiBundle == null || (str8 = poiBundle.enterMethod) == null) {
                str8 = "";
            }
            jSONObject2.put("poi_enter_method", str8);
            if (poiBundle == null || (str9 = poiBundle.from) == null) {
                str9 = "";
            }
            jSONObject2.put("poi_enter_page", str9);
            String str12 = c20787716Ga.LJIIJJI.get("75_full_flag");
            if (str12 == null) {
                str12 = "";
            }
            jSONObject2.put("75_full_flag", str12);
            jSONObject.put("log_options", jSONObject2);
            for (Map.Entry<String, String> entry : c20787716Ga.LJ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.pre25", "bucomrad", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZ(String str, String str2) {
        if (str == null) {
            return "";
        }
        List<String> list = C028L.LIZ;
        Pair[] pairArr = new Pair[1];
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("trace_session_id", str2);
        String strLIZ = C028L.LIZ(str, MapsKt__MapsKt.mutableMapOf(pairArr), null, 12);
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    public static String LIZJ(int i, String pic) throws JSONException {
        Intrinsics.checkNotNullParameter(pic, "pic");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("photo_info", pic);
            jSONObject.put("current_index", i + 1);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.pre25", "bupicrad", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
