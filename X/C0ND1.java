package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mall_exposure_event_async_report")
/* renamed from: X.0ND1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND1 {
    public static final C0ND1 LIZ = new C0ND1();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "mall_exposure_event_async_report", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
