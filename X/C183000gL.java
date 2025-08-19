package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_toolbar_prompt_priority")
/* renamed from: X.00gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C183000gL {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_toolbar_prompt_priority", 31744, true);
    }
}
