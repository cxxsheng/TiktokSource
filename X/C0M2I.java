package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("compilation_request_count_opt")
/* renamed from: X.0M2I, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2I {
    public static final C0M2J LIZ;

    static {
        C0M2J c0m2j = new C0M2J();
        C0M2J c0m2j2 = (C0M2J) ABManager.getInstance().getValueSafely(true, "compilation_request_count_opt", 31744, C0M2J.class, c0m2j);
        if (c0m2j2 != null) {
            c0m2j = c0m2j2;
        }
        LIZ = c0m2j;
    }
}
