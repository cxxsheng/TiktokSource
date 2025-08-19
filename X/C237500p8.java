package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("main_activity_async_inflater_logic_ab")
/* renamed from: X.00p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C237500p8 {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "main_activity_async_inflater_logic_ab", 31744, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.MainActivityAsyncInflaterLogicAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
