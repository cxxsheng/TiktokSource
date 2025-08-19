package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_upload_continue_from_breakpoint")
/* renamed from: X.0TKR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKR {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_upload_continue_from_breakpoint", 31744, false);
    }
}
