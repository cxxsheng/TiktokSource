package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;

@NoCache
@ABKey("shake_stage")
/* renamed from: X.016e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3209016e {
    public static int LIZ = -1;

    public static int LIZ() {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        int intValue = ABManager.getInstance().getIntValue(false, "shake_stage", 31744, 0);
        LIZ = intValue;
        return intValue;
    }
}
