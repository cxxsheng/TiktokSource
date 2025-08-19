package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("square_question_cache_config")
/* renamed from: X.13I2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13I2 {
    public static final C13I3 LIZ;

    static {
        C13I3 c13i3 = new C13I3();
        C13I3 c13i32 = (C13I3) ABManager.getInstance().getValueSafely(true, "square_question_cache_config", 31744, C13I3.class, c13i3);
        if (c13i32 != null) {
            c13i3 = c13i32;
        }
        LIZ = c13i3;
    }
}
