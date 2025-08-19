package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("related_preload_opt_ab")
/* renamed from: X.07hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1975307hk {
    public static final C1975407hl LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        return LIZ.LIZIZ();
    }

    static {
        C1975407hl c1975407hl = new C1975407hl();
        C1975407hl c1975407hl2 = (C1975407hl) ABManager.getInstance().getValueSafely(true, "related_preload_opt_ab", 31744, C1975407hl.class, c1975407hl);
        if (c1975407hl2 != null) {
            c1975407hl = c1975407hl2;
        }
        LIZ = c1975407hl;
    }
}
