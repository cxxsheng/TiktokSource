package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.update.UpdateActivity;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;

/* renamed from: X.120J, reason: invalid class name */
/* loaded from: classes35.dex */
public class C120J extends TransmitThread {
    public CallbackRunnable _d_p;
    public final C120L u = new C120L();
    public volatile boolean v = false;
    public final /* synthetic */ UpdateActivity w;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LJ();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final synchronized void LIZLLL() {
        this.v = true;
    }

    public final void LJ() throws InterruptedException {
        while (true) {
            try {
                Thread.sleep(1500L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd30", "com_ss_android_ugc_aweme_update_UpdateActivity$UpdateProgressThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!this.w.b.LJIIJJI()) {
                break;
            }
            this.w.b.LJI(this.u);
            Message messageObtainMessage = this.w.c.obtainMessage(1);
            messageObtainMessage.obj = this.u;
            synchronized (this) {
                if (this.v) {
                    break;
                } else {
                    this.w.c.sendMessage(messageObtainMessage);
                }
            }
        }
        if (!this.v) {
            this.w.c.sendEmptyMessage(2);
        }
    }

    public C120J(UpdateActivity updateActivity) {
        this.w = updateActivity;
    }
}
