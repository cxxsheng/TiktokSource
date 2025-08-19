package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;

/* renamed from: X.0zev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908660zev {
    public static void LIZ(C1909230zfq c1909230zfq, String str) {
        String str2 = "0";
        if (TextUtils.isEmpty(str)) {
            c1909230zfq.LIZLLL("poi_device_samecity", "0");
            return;
        }
        c1909230zfq.LIZLLL("poi_city", str);
        if (HostServiceUtilsKt.LJIILL().LIZ(str)) {
            str2 = ProfileManager.VERSION;
        }
        c1909230zfq.LIZLLL("poi_device_samecity", str2);
    }

    public static void LIZIZ(PoiBundle poiBundle, String str, C1909230zfq c1909230zfq) {
        C412020Fyv c412020FyvLIZ;
        if (poiBundle != null) {
            if (!TextUtils.isEmpty(poiBundle.backendType)) {
                c1909230zfq.LIZLLL("poi_backend_type", poiBundle.backendType);
            }
            if (!TextUtils.isEmpty(poiBundle.bizCode)) {
                c1909230zfq.LIZLLL("biz_code", poiBundle.bizCode);
            }
            LIZ(c1909230zfq, poiBundle.cityCode);
        }
        HashMap<String, String> map = new HashMap<>(c1909230zfq.LIZ);
        if (poiBundle != null && !TextUtils.isEmpty(poiBundle.sessionId) && (c412020FyvLIZ = C412030Fyw.LIZ(poiBundle.sessionId)) != null) {
            c412020FyvLIZ.LIZ(null, map);
        }
        C1015280cPz.LIZJ(str, map);
    }
}
