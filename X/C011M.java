package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("network_notice_time")
/* renamed from: X.011M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011M {
    public static final long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    static {
        long longValue = ABManager.getInstance().getLongValue(true, "network_notice_time", 31744, 15000L);
        if (longValue <= 0) {
            longValue = 15000;
        }
        LIZ = longValue;
    }
}
