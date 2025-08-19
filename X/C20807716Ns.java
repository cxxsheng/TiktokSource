package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;

@ABKey("delivery_goods_detail_cache_and_live_prefetch_render")
/* renamed from: X.16Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20807716Ns {
    public static final C20808216Nx LIZ;

    public static boolean LIZ() {
        return LIZ.LIZJ();
    }

    public static boolean LIZIZ() {
        return LIZ.LIZLLL();
    }

    static {
        C20808216Nx c20808216Nx = new C20808216Nx(false, false, null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        C20808216Nx c20808216Nx2 = (C20808216Nx) ABManager.getInstance().getValueSafely(true, "delivery_goods_detail_cache_and_live_prefetch_render", 31744, C20808216Nx.class, c20808216Nx);
        if (c20808216Nx2 != null) {
            c20808216Nx = c20808216Nx2;
        }
        LIZ = c20808216Nx;
    }
}
