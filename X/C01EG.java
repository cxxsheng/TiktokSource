package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("room_data_decode_opt")
/* renamed from: X.01EG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EG {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C01EV.LIZIZ() || ABManager.getInstance().getIntValue(true, "room_data_decode_opt", 31744, 0) > 0) {
            z = true;
        }
        LIZ = z;
    }
}
