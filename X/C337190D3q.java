package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;

/* renamed from: X.0D3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337190D3q {
    public static final int LIZ = ECSettingKeys.getINNER_FLOW_FPS_OPT();

    public static boolean LIZ() {
        int i = LIZ;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        int i = LIZ;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }
}
