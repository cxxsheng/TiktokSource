package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_mob_delete_opt")
/* renamed from: X.0ZxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920630ZxK {
    public static final C920630ZxK LIZ = new C920630ZxK();
    public static final boolean LIZIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        boolean booleanValue = false;
        if (aBManager != null) {
            booleanValue = aBManager.getBooleanValue(true, "live_mob_delete_opt", 31744, false);
        }
        LIZIZ = booleanValue;
    }
}
