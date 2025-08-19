package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0HUU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUU {
    public static final void LIZ(Function0<Unit> function0) {
        int iMyTid = Process.myTid();
        Integer numValueOf = null;
        try {
            numValueOf = Integer.valueOf(Process.getThreadPriority(iMyTid));
            Process.setThreadPriority(iMyTid, numValueOf.intValue() - 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.ini.TicketInitThreadManagerKt", "runWithHighPriority", "java/lang/Throwable", ProfileManager.VERSION);
            C812910Vny.LIZJ(6, "InitTaskManager", "setThreadPriority failed", th);
        }
        function0.invoke();
        if (numValueOf != null) {
            try {
                Process.setThreadPriority(iMyTid, numValueOf.intValue());
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sd.bdticketguard.ini.TicketInitThreadManagerKt", "runWithHighPriority", "java/lang/Throwable", ProfileManager.VERSION);
                C812910Vny.LIZJ(6, "InitTaskManager", "restoreThreadPriority failed", th2);
            }
        }
    }
}
