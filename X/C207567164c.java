package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.164c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207567164c {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1909230zfq c1909230zfq, PoiBundle poiBundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (poiBundle != null && poiBundle.enterBy75Page) {
            str = "75";
        } else {
            str = "full";
        }
        c1909230zfq.LJ("enter_from", "poi_page");
        c1909230zfq.LJ("75_full_flag", str);
        String str8 = null;
        if (poiBundle != null) {
            str2 = poiBundle.backendType;
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("poi_backend_type", str2);
        if (poiBundle != null) {
            str3 = poiBundle.poiId;
        } else {
            str3 = null;
        }
        c1909230zfq.LJ("poi_id", str3);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        if (poiBundle != null) {
            str4 = poiBundle.cityCode;
        } else {
            str4 = null;
        }
        if (!interfaceC207658167pLJIILL.LIZ(str4)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        c1909230zfq.LJ("poi_device_samecity", str5);
        if (poiBundle != null) {
            str6 = poiBundle.enterId;
        } else {
            str6 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str6);
        if (poiBundle != null) {
            str7 = poiBundle.from;
        } else {
            str7 = null;
        }
        c1909230zfq.LJ("poi_enter_page", str7);
        if (poiBundle != null) {
            str8 = poiBundle.enterMethod;
        }
        c1909230zfq.LJ("poi_enter_method", str8);
        c1909230zfq.LJ("poi_pic_mode", "2");
        c1909230zfq.LIZLLL("is_check_in_video", "0");
    }

    public static void LIZJ(PoiBundle poiBundle, String str, String str2, String str3, String str4, String str5) {
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("top_pic_status", str);
        c1909230zfq.LJ("section_type", str2);
        c1909230zfq.LJ("is_video", str5);
        if (str3 != null) {
            c1909230zfq.LIZLLL("module_name", str3);
        }
        if (str4 != null) {
            c1909230zfq.LIZLLL("tab_name", str4);
        }
        LIZ(c1909230zfq, poiBundle);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …}\n            }.builder()");
        C1015280cPz.LIZJ("show_poi_pic_operation", map);
    }

    public static void LIZIZ(PoiBundle poiBundle, String str, String str2, String str3, String str4, String str5, String str6) {
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("top_pic_status", str2);
        c1909230zfq.LJ("enter_method", str);
        c1909230zfq.LJ("section_type", str3);
        c1909230zfq.LJ("is_video", str6);
        if (str4 != null) {
            c1909230zfq.LIZLLL("module_name", str4);
        }
        if (str5 != null) {
            c1909230zfq.LIZLLL("tab_name", str5);
        }
        LIZ(c1909230zfq, poiBundle);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …}\n            }.builder()");
        C1015280cPz.LIZJ("poi_pic_operation", map);
    }
}
