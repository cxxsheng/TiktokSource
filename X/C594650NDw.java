package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("bdx_web_shopping_start_pre_create_v2")
/* renamed from: X.0NDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594650NDw {
    public static final C594650NDw LIZ = new C594650NDw();

    public static C8364038l LIZ() {
        return (C8364038l) ABManager.getInstance().getValueSafely(true, "bdx_web_shopping_start_pre_create_v2", 31744, C8364038l.class, null);
    }

    public static boolean LIZIZ() {
        Integer numLIZ;
        C8364038l c8364038lLIZ = LIZ();
        if (c8364038lLIZ != null && (numLIZ = c8364038lLIZ.LIZ()) != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }
}
