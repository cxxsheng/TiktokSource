package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("profile_preload_opt_ab")
/* renamed from: X.07hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1975507hm {
    public static final C2329641G0x LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if ((LIZ.LIZ() & 128) > 0) {
            return true;
        }
        return false;
    }

    static {
        C2329641G0x c2329641G0x = new C2329641G0x();
        C2329641G0x c2329641G0x2 = (C2329641G0x) ABManager.getInstance().getValueSafely(true, "profile_preload_opt_ab", 31744, C2329641G0x.class, c2329641G0x);
        if (c2329641G0x2 != null) {
            c2329641G0x = c2329641G0x2;
        }
        LIZ = c2329641G0x;
    }
}
