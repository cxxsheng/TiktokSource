package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_prestream_auto_enter_adapt_lite")
/* renamed from: X.00cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C157200cB {
    public static final boolean LIZ;

    static {
        new C157200cB();
        LIZ = ABManager.getInstance().getBooleanValue(true, "live_prestream_auto_enter_adapt_lite", 31744, true);
    }
}
