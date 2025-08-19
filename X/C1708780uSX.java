package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("im_send_message_track_fix_enable")
/* renamed from: X.0uSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708780uSX {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "im_send_message_track_fix_enable", 31744, 0);

    public static boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
