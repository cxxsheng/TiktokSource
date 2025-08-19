package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

@ABKey("delivery_goods_detail_pre_page_prefetch")
/* renamed from: X.16Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20807516Nq {
    public static final C20807416Np LIZ;

    public static boolean LIZ() {
        if (!C20807716Ns.LIZ() && !C20807716Ns.LIZIZ()) {
            return LIZ.LIZ();
        }
        return false;
    }

    static {
        C20807416Np c20807416Np = new C20807416Np(false, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, null, null, null, false);
        C20807416Np c20807416Np2 = (C20807416Np) ABManager.getInstance().getValueSafely(true, "delivery_goods_detail_pre_page_prefetch", 31744, C20807416Np.class, c20807416Np);
        if (c20807416Np2 != null) {
            c20807416Np = c20807416Np2;
        }
        LIZ = c20807416Np;
    }

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        C20808216Nx c20808216Nx = C20807716Ns.LIZ;
        if ((Intrinsics.areEqual("deliver", str) && C20807716Ns.LIZ.LIZJ()) || ((Intrinsics.areEqual("deliver", str) && C20807716Ns.LIZ.LIZLLL()) || !Intrinsics.areEqual("deliver", str))) {
            return false;
        }
        return LIZ.LIZ();
    }
}
