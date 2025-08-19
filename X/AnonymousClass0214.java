package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0214, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0214 implements Runnable {
    public CallbackRunnable _d_p;
    public Function0<Unit> a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Function0<Unit> function0 = this.a;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.ite1.ItemShowFreqManager$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZJ("ItemShowFreqManager", "handle", e);
        }
    }
}
