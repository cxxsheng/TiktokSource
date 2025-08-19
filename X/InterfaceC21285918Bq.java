package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AnrSafeModeOpt")
/* renamed from: X.18Bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21285918Bq {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "AnrSafeModeOpt", 31744, -1);
        LIZ = intValue;
        if (intValue <= 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
