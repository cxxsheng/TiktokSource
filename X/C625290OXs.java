package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import java.util.Map;

/* renamed from: X.0OXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C625290OXs {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C625170OXg LIZ;

    public final void LIZ() {
        final Map<String, String> value = this.LIZ.LIZ.getValue();
        final int iIntValue = this.LIZ.LIZIZ.getValue().intValue();
        final int iIntValue2 = this.LIZ.LIZJ.getValue().intValue();
        final String value2 = this.LIZ.LIZLLL.getValue();
        final String value3 = this.LIZ.LJ.getValue();
        final int iIntValue3 = this.LIZ.LJFF.getValue().intValue();
        final int iIntValue4 = this.LIZ.LJI.getValue().intValue();
        final int iIntValue5 = this.LIZ.LJII.getValue().intValue();
        final int iIntValue6 = this.LIZ.LJIIIIZZ.getValue().intValue();
        final int iIntValue7 = this.LIZ.LJIIIZ.getValue().intValue();
        final int iIntValue8 = this.LIZ.LJIIJ.getValue().intValue();
        new ECEventV3(value, iIntValue, iIntValue2, value2, value3, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, iIntValue8) { // from class: X.0OY2
            {
                super("livesdk_ecom_entrance_show_status");
                for (Map.Entry<String, String> entry : value.entrySet()) {
                    LIZLLL(entry.getKey(), entry.getValue());
                }
                LIZIZ(iIntValue, "anchor_with_commerce_permission");
                LIZIZ(iIntValue2, "has_commerce_goods");
                LIZLLL("ecom_entrance_show_status", value2);
                LIZLLL("extra_message", value3);
                LIZIZ(iIntValue3, "report_when_enter");
                LIZIZ(iIntValue4, "room_cart_valid");
                LIZIZ(iIntValue5, "room_cart_show_cart");
                LIZIZ(iIntValue6, "request_live_promotions");
                LIZIZ(iIntValue7, "request_has_goods");
                LIZIZ(iIntValue8, "request_show_cart");
            }
        }.LJII();
    }

    public C625290OXs(C625170OXg c625170OXg) {
        this.LIZ = c625170OXg;
    }
}
