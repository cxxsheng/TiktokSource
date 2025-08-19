package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("preload_familiar_classes_type")
/* renamed from: X.01A7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01A7 {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "preload_familiar_classes_type", 31744, 0);
        LIZ = intValue;
        if (intValue == 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
