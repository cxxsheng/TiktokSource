package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0THE, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0THE {
    @JvmStatic
    public static boolean LIZ() {
        boolean zBooleanValue = false;
        if (!C704590Rde.LIZLLL()) {
            return false;
        }
        try {
            Boolean silentShareConfigurable = C01Z8.LIZIZ.LIZ.getSilentShareConfigurable();
            Intrinsics.checkNotNull(silentShareConfigurable);
            zBooleanValue = silentShareConfigurable.booleanValue();
            return zBooleanValue;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.pub36", "ena2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return zBooleanValue;
        }
    }
}
