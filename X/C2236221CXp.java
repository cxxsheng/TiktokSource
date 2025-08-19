package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_topic_publish_with_template")
/* renamed from: X.1CXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236221CXp {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_topic_publish_with_template", 31744, 0);
        if (intValue > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (intValue != 2) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
