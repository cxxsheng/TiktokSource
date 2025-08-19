package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1239480iFb implements Runnable {
    public CallbackRunnable _d_p;
    public final Function0<Unit> a;
    public final boolean b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                this.a.invoke();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.lau.uti.tee39", "ru", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "TeenLaunchTaskManager.run exception");
            }
        } finally {
            boolean z = C1239470iFa.LIZ;
            C1239470iFa.LIZLLL(this, this.b);
        }
    }

    public RunnableC1239480iFb(Function0<Unit> callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = z;
    }
}
