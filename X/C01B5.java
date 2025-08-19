package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_guide_daily_page_enable")
/* renamed from: X.01B5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01B5 {
    public static int LIZ() {
        return ABManager.getInstance().getIntValue(true, "live_guide_daily_page_enable", 31744, 0);
    }
}
