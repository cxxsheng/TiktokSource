package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_feed_style")
/* renamed from: X.0Z97, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z97 {
    public static final int LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_ai_feed_style", 31744, 1);
        LIZ = intValue;
        if (intValue != 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (intValue != 1) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
