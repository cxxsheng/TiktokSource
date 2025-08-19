package X;

import com.bytedance.ies.abmock.ABManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0KOZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KOZ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(boolean z) {
        if (C2268221DjV.LIZ().getAccountService().isTeenModeOn()) {
            if (z) {
                return ABManager.getInstance().getIntValue(true, "teen_new_multi_texture_1080_id", 31744, 10948771);
            }
            return ABManager.getInstance().getIntValue(true, "teen_new_multi_texture_720_id", 31744, 10948671);
        }
        if (z) {
            return 4598299;
        }
        return 4598295;
    }
}
