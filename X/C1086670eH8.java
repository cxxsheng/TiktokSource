package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_compilation_video_modify_permission")
/* renamed from: X.0eH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086670eH8 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_compilation_video_modify_permission", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
