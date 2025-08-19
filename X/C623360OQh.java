package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import java.util.Map;

/* renamed from: X.0OQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623360OQh extends AbstractC621950OKw {
    @Override // com.bytedance.android.livesdk.livecommerce.event.ECEventV3
    public final ECEventV3 LJ(Map map) {
        super.LJ(map);
        return this;
    }

    public final void LJIIJJI(Map map) {
        super.LJ(map);
    }

    public final void LJIIL(String str, String str2, String str3, Map map, Map map2) {
        super.LJ(map);
        super.LJ(map2);
        LIZLLL("commodity_id", str);
        LIZLLL("commodity_type", str2);
        LIZLLL("product_id", str3);
    }

    public C623360OQh(String str, String str2, String str3, String str4, C0OV6 c0ov6) {
        super(c0ov6, "livesdk_product_entrance_click");
        LIZLLL("anchor_id", str);
        LIZLLL("room_id", str2);
        if (!TextUtils.equals(str4, "not_report")) {
            LIZLLL("click_area", str4);
        }
        LIZLLL("ecom_entrance_form", str3);
    }
}
