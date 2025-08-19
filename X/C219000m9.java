package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("use_new_fragment_identify")
/* renamed from: X.00m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C219000m9 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "use_new_fragment_identify", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
