package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_full_screen_diamond_tabs")
/* renamed from: X.0brR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993860brR {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_full_screen_diamond_tabs", 31744, 0) <= 0 || C994500bsT.LIZ()) {
            z = false;
        }
        LIZ = z;
    }
}
