package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.02ZN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZN {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(long j, String str, String str2) throws NumberFormatException {
        if (str2 != null && str2.length() != 0) {
            try {
                j = Long.parseLong(str2);
                return j;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ba.js.rep20", "saftlon", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                ALogger.e("ReplayRoomActionHandler", O.C(str, " is not long ", str2, ", ", e.getMessage()));
            }
        }
        return j;
    }
}
