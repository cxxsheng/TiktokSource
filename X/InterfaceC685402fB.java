package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("kita_fps_test")
/* renamed from: X.02fB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC685402fB {
    public static final int LIZ;

    static {
        int intValue = 70;
        if (!C1IIL.LJ()) {
            intValue = ABManager.getInstance().getIntValue(true, "kita_fps_test", 31744, 70);
        }
        LIZ = intValue;
    }
}
