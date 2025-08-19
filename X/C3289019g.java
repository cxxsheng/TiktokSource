package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("agg_card_dynamic_type_control")
/* renamed from: X.019g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3289019g {
    @JvmStatic
    public static final int LIZ() {
        int intValue = 1;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "agg_card_dynamic_type_control", 31744, 1);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv749", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }
}
