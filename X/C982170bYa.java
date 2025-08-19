package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ls_memory_leak_fix")
/* renamed from: X.0bYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982170bYa {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "ls_memory_leak_fix", 31744, 0);

    public static boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
