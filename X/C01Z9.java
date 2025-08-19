package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Z9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Z9 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        try {
            Boolean smartisanDataSharingSwitch = C01Z8.LIZIZ.LIZ.getSmartisanDataSharingSwitch();
            Intrinsics.checkNotNull(smartisanDataSharingSwitch);
            return smartisanDataSharingSwitch.booleanValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sma63.sma64", "isdsha5ena2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return false;
        }
    }
}
