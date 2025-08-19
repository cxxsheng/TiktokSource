package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.16Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20782616Eb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC20782716Ec a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC1866720yZH mobEvent = PlatformAbility.LIZIZ.getMobEvent();
            AbstractC20782716Ec abstractC20782716Ec = this.a;
            mobEvent.LJIIIZ(abstractC20782716Ec.LIZ, abstractC20782716Ec.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.met2.BaseMetricsEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public RunnableC20782616Eb(AbstractC20782716Ec abstractC20782716Ec) {
        this.a = abstractC20782716Ec;
    }
}
