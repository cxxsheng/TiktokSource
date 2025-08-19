package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("live_huoshan_remove_fragment_enable")
/* renamed from: X.010u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3069010u {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "live_huoshan_remove_fragment_enable", 31744, false);
    }
}
