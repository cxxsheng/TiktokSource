package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ai_summary_button")
/* renamed from: X.0Z8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899020Z8n {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_summary_button", 31744, 1) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
