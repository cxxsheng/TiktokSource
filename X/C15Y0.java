package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Y0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15Y0 extends ECEventV3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15Y0(String str, String str2, String productType) {
        super("livesdk_create_product_buynow_click");
        Intrinsics.checkNotNullParameter(productType, "productType");
        LIZLLL("anchor_id", str);
        LIZLLL("room_id", str2);
        LIZLLL("live_product_type", productType);
    }
}
