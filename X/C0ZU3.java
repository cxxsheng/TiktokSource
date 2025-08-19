package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_preview_player_layout_fix")
/* renamed from: X.0ZU3, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZU3 {
    public static final C0ZU9 LIZ;

    static {
        C0ZU9 c0zu9 = new C0ZU9();
        C0ZU9 c0zu92 = (C0ZU9) ABManager.getInstance().getValueSafely(true, "live_preview_player_layout_fix", 31744, C0ZU9.class, c0zu9);
        if (c0zu92 != null) {
            c0zu9 = c0zu92;
        }
        LIZ = c0zu9;
    }
}
