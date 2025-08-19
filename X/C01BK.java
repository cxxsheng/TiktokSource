package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("studio_optim_sidebar_text_disappear_time")
/* renamed from: X.01BK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BK {
    public static long LIZ() {
        return ABManager.getInstance().getLongValue(true, "studio_optim_sidebar_text_disappear_time", 31744, 0L);
    }
}
