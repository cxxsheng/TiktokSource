package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;

/* renamed from: X.1GW0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GW0 extends ECEventV3 {
    public /* synthetic */ C1GW0() {
        this(0, "");
    }

    public C1GW0(int i, String str) {
        super("livesdk_coupon_load_status");
        LIZIZ(i, "status");
        LIZLLL("page", "entry");
        if (str != null) {
            LIZLLL("error_msg", str);
        }
    }
}
