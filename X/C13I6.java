package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("long_video_question_cache_config")
/* renamed from: X.13I6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13I6 {
    public static final C13I5 LIZ;

    static {
        C13I5 c13i5 = new C13I5();
        C13I5 c13i52 = (C13I5) ABManager.getInstance().getValueSafely(true, "long_video_question_cache_config", 31744, C13I5.class, c13i5);
        if (c13i52 != null) {
            c13i5 = c13i52;
        }
        LIZ = c13i5;
    }
}
