package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1577000r1z {
    public static void LIZ(String event, Function1 paramsBuilder) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        try {
            HashMap map = new HashMap();
            paramsBuilder.invoke(map);
            MiddlewareLiveLogger.inst().sendLog(event, map, new C274780Aj3(), IRoom.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.ut.bas241", "sene", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "BaseAppLogger");
        }
    }
}
