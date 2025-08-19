package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.160d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207464160d implements C0WER {
    public final C207461160a LIZ;

    public final void LIZIZ() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        PoiBundle poiBundle = this.LIZ.LIZIZ;
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        c1909230zfq.LJ("enter_method", "poi_detail");
        String str6 = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        c1909230zfq.LJ("poi_id", str);
        if (poiBundle != null) {
            str2 = poiBundle.backendType;
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("poi_backend_type", str2);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        if (poiBundle != null) {
            str3 = poiBundle.cityCode;
        } else {
            str3 = null;
        }
        boolean zLIZ = interfaceC207658167pLJIILL.LIZ(str3);
        String str7 = ProfileManager.VERSION;
        if (!zLIZ) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        c1909230zfq.LJ("poi_device_samecity", str4);
        if (poiBundle != null) {
            str5 = poiBundle.enterId;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str5);
        if (poiBundle != null) {
            str6 = poiBundle.from;
        }
        c1909230zfq.LJ("poi_enter_page", str6);
        if (!this.LIZ.LJ) {
            str7 = "0";
        }
        c1909230zfq.LJ("is_favorite_poi", str7);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("poi_screenshot_tab_show", map);
    }

    public C207464160d(C207461160a env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.LIZ = env;
    }

    @Override // X.C0WER
    public final void LIZ(String clickArea) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        PoiBundle poiBundle = this.LIZ.LIZIZ;
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        c1909230zfq.LJ("enter_method", "poi_detail");
        String str6 = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        c1909230zfq.LJ("poi_id", str);
        if (poiBundle != null) {
            str2 = poiBundle.backendType;
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("poi_backend_type", str2);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        if (poiBundle != null) {
            str3 = poiBundle.cityCode;
        } else {
            str3 = null;
        }
        boolean zLIZ = interfaceC207658167pLJIILL.LIZ(str3);
        String str7 = ProfileManager.VERSION;
        if (!zLIZ) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        c1909230zfq.LJ("poi_device_samecity", str4);
        if (poiBundle != null) {
            str5 = poiBundle.enterId;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str5);
        if (poiBundle != null) {
            str6 = poiBundle.from;
        }
        c1909230zfq.LJ("poi_enter_page", str6);
        if (!this.LIZ.LJ) {
            str7 = "0";
        }
        c1909230zfq.LJ("is_favorite_poi", str7);
        c1909230zfq.LJ("click_area", clickArea);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("poi_screenshot_tab_click", map);
    }
}
