package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_player_manager_fix")
/* renamed from: X.0Z8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898970Z8i {
    public static final C898970Z8i LIZ = new C898970Z8i();
    public static final boolean LIZIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        boolean booleanValue = false;
        if (aBManager != null) {
            booleanValue = aBManager.getBooleanValue(true, "live_player_manager_fix", 31744, false);
        }
        LIZIZ = booleanValue;
    }
}
