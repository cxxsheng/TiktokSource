package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("life_large_mode_compat_v2")
/* renamed from: X.0979, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0979 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new AnonymousClass0979();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "life_large_mode_compat_v2", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
