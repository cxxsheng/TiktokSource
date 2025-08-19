package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("main_page_touch_opt_ab")
/* renamed from: X.01Bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C335001Bp {
    public static final boolean LIZ;

    static {
        new C335001Bp();
        LIZ = ABManager.getInstance().getBooleanValue(true, "main_page_touch_opt_ab", 31744, false);
    }
}
