package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("live_fetch_broadcast_plugin_opt")
/* renamed from: X.00gC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C182100gC {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "live_fetch_broadcast_plugin_opt", 31744, false);
    }
}
