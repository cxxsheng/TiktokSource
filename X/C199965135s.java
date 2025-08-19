package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("general_question_config")
/* renamed from: X.135s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199965135s {
    public static final C199963135q LIZ;

    static {
        C199963135q c199963135q = new C199963135q();
        C199963135q c199963135q2 = (C199963135q) ABManager.getInstance().getValueSafely(true, "general_question_config", 31744, C199963135q.class, c199963135q);
        if (c199963135q2 != null) {
            c199963135q = c199963135q2;
        }
        LIZ = c199963135q;
    }
}
