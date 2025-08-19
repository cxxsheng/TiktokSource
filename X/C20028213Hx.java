package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("question_cache_config")
/* renamed from: X.13Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20028213Hx {
    public static final C20028113Hw LIZ;

    static {
        C20028113Hw c20028113Hw = new C20028113Hw();
        C20028113Hw c20028113Hw2 = (C20028113Hw) ABManager.getInstance().getValueSafely(true, "question_cache_config", 31744, C20028113Hw.class, c20028113Hw);
        if (c20028113Hw2 != null) {
            c20028113Hw = c20028113Hw2;
        }
        LIZ = c20028113Hw;
    }
}
