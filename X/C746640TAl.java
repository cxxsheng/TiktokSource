package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("forbid_save_local_watermark")
/* renamed from: X.0TAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746640TAl {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "forbid_save_local_watermark", 31744, false)) {
            return true;
        }
        return false;
    }
}
