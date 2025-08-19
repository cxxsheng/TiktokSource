package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("feed_live_header_new_start")
/* renamed from: X.00ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C197800ij {
    public static final boolean LIZ;

    static {
        new C197800ij();
        LIZ = ABManager.getInstance().getBooleanValue(true, "feed_live_header_new_start", 31744, false);
    }
}
