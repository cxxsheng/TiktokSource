package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_tab_reverse")
/* renamed from: X.01V9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01V9 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_tab_reverse", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
        LIZIZ = z;
    }
}
