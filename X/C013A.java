package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("hotsoon_video_page_enter_room_opt")
/* renamed from: X.013A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013A {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hotsoon_video_page_enter_room_opt", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
