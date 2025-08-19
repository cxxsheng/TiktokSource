package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_preview_player_pre_prepare_opt")
/* renamed from: X.0ZUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904820ZUv {
    public static final C0ZV5 LIZ;

    static {
        C0ZV5 c0zv5 = new C0ZV5();
        C0ZV5 c0zv52 = (C0ZV5) ABManager.getInstance().getValueSafely(true, "live_preview_player_pre_prepare_opt", 31744, C0ZV5.class, c0zv5);
        if (c0zv52 != null) {
            c0zv5 = c0zv52;
        }
        LIZ = c0zv5;
    }
}
