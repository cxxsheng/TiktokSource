package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20579615Xz {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final void LIZIZ(String str) {
        C15Y0 c15y0 = new C15Y0(this.LIZ, this.LIZIZ, this.LIZJ);
        if (str == null) {
            str = "";
        }
        c15y0.LIZLLL("attribute_name", str);
        c15y0.LJII();
    }

    public final void LIZ(String str, boolean z) {
        String str2;
        final String str3 = this.LIZ;
        final String str4 = this.LIZIZ;
        final String str5 = this.LIZJ;
        ECEventV3 eCEventV3 = new ECEventV3(str3, str4, str5) { // from class: X.15Xx
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("livesdk_create_product_buynow_auto_code_show");
                Intrinsics.checkNotNullParameter(str5, "productType");
                LIZLLL("anchor_id", str3);
                LIZLLL("room_id", str4);
                LIZLLL("live_product_type", str5);
            }
        };
        if (z) {
            str2 = "auto";
        } else {
            str2 = "manual";
        }
        eCEventV3.LIZLLL("auto_type", str2);
        if (str == null) {
            str = "";
        }
        eCEventV3.LIZLLL("attribute_name", str);
        eCEventV3.LJII();
    }

    public C20579615Xz(String str, String str2, String productType) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = productType;
    }

    public final void LIZJ(String str, String str2, boolean z) {
        String str3;
        C15Y0 c15y0 = new C15Y0(this.LIZ, this.LIZIZ, this.LIZJ);
        if (str == null) {
            str = "";
        }
        c15y0.LIZLLL("attribute_name", str);
        c15y0.LIZLLL("click_area", str2);
        if (z) {
            str3 = "auto";
        } else {
            str3 = "manual";
        }
        c15y0.LIZLLL("auto_type", str3);
        c15y0.LJII();
    }
}
