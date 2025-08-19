package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_feed_backup")
/* renamed from: X.02vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C786802vX {
    public static final C786902vY LIZ;

    static {
        C786902vY c786902vY = new C786902vY(false, 1);
        C786902vY c786902vY2 = (C786902vY) ABManager.getInstance().getValueSafely(true, "live_feed_backup", 31744, C786902vY.class, c786902vY);
        if (c786902vY2 != null) {
            c786902vY = c786902vY2;
        }
        LIZ = c786902vY;
    }
}
