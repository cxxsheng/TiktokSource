package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("tools_opt_collect_service")
/* renamed from: X.0GbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422910GbO {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "tools_opt_collect_service", 31744, false);
    }
}
