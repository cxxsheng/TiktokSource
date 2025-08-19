package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.0jFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277980jFh {
    public static final boolean LIZ;

    static {
        LIZ = ABManager.getInstance().getBooleanValue(true, "linker_mprotect_opt_enable", 31744, false);
        C1277910jFa c1277910jFa = (C1277910jFa) ABManager.getInstance().getValueSafely(true, "a_hook_opt", 31744, C1277910jFa.class, InterfaceC1278000jFj.LIZ);
        if (c1277910jFa != null && c1277910jFa.LIZ) {
            LIZ = false;
        }
    }
}
