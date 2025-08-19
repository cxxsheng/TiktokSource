package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import kotlin.jvm.JvmStatic;

@ABKey("main_viewpager_lazy_opt_ab_v2")
/* renamed from: X.0XT5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XT5 {
    public static final C0XT6 LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        BootHomeStyleService.LIZ.getClass();
        return BootHomeStyleService.Companion.LIZ().LIZLLL("side");
    }

    static {
        C0XT6 c0xt6 = new C0XT6();
        C0XT6 c0xt62 = (C0XT6) ABManager.getInstance().getValueSafely(true, "main_viewpager_lazy_opt_ab_v2", 31744, C0XT6.class, c0xt6);
        if (c0xt62 != null) {
            c0xt6 = c0xt62;
        }
        LIZ = c0xt6;
    }
}
