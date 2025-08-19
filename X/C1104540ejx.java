package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("search_gold_refactor")
/* renamed from: X.0ejx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104540ejx {
    public static final int LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Integer LIZIZ() {
        if (LIZ()) {
            return Integer.valueOf(LIZ);
        }
        return null;
    }

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "search_gold_refactor", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.ex.SearchGoldLogicRefacExp", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
