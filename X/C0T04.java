package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_publish_flash_stickers")
/* renamed from: X.0T04, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T04 {
    @JvmStatic
    public static final boolean LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "enable_publish_flash_stickers", 31744, 0);
        if ((intValue == 1 || intValue == 2) && C0L8U.LIZ()) {
            return true;
        }
        return false;
    }
}
