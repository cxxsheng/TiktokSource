package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("seek_bar_hot_zone_uni")
/* renamed from: X.018E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018E {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "seek_bar_hot_zone_uni", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
