package X;

import android.content.Context;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.experiment.EnableSafeModeLazyExperiment;
import com.ss.android.ugc.aweme.legoImp.task.crash.SmartProtectorCallbackImpl;

/* renamed from: X.0ikt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258880ikt {
    public static volatile boolean LIZ;

    public static synchronized void LIZIZ() {
        if (C709802j7.LIZIZ()) {
            Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0ikv
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    C2370751HkU.LIZIZ().LIZ(System.currentTimeMillis(), CrashType.JAVA.getName(), str);
                }
            }, CrashType.LAUNCH);
            Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0iku
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    C2370751HkU.LIZIZ().LIZ(System.currentTimeMillis(), CrashType.JAVA.getName(), str);
                }
            }, CrashType.JAVA);
        }
    }

    public static synchronized void LIZ(Context context) {
        if (LIZ) {
            return;
        }
        if (C709802j7.LIZIZ() || C709802j7.LIZ().contains(":safemode")) {
            if (!((Boolean) EnableSafeModeLazyExperiment.LIZ.getValue()).booleanValue()) {
                C2370751HkU.LIZIZ().LJ(context, C709802j7.LIZIZ(), new SmartProtectorCallbackImpl(context));
            } else {
                C2370751HkU.LIZIZ().LJI(context, C709802j7.LIZIZ(), new SmartProtectorCallbackImpl(context));
            }
            LIZIZ();
        }
        LIZ = true;
    }
}
