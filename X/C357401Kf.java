package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("player_background_sleep_experiment")
/* renamed from: X.01Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C357401Kf {
    public static final C357401Kf LIZ = new C357401Kf();
    public static final int LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "player_background_sleep_experiment", 31744, 0);
        LIZIZ = intValue;
        if (intValue <= 0) {
            z = false;
        }
        LIZJ = z;
    }
}
