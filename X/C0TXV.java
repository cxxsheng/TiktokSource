package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_save_local_watermark_metadata")
/* renamed from: X.0TXV, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXV {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "enable_save_local_watermark_metadata", 31744, true)) {
            return true;
        }
        return false;
    }
}
