package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;

/* renamed from: X.120K, reason: invalid class name */
/* loaded from: classes35.dex */
public class C120K extends TransmitThread {
    public CallbackRunnable _d_p;
    public volatile boolean u;
    public final /* synthetic */ UpdateHelper v;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL() throws InterruptedException {
        int i;
        UpdateHelper.LJIJJLI();
        while (true) {
            try {
                Thread.sleep(1500L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd21", "com_ss_android_ugc_aweme_update_UpdateHelper$UpdateNotifyThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
            }
            synchronized (this.v.LJJIJIL) {
                if (!this.u) {
                    if (this.v.LJJIJIIJIL) {
                        UpdateHelper updateHelper = this.v;
                        C120L c120l = updateHelper.LJJIJIL;
                        long j = c120l.LIZ;
                        long j2 = c120l.LIZIZ;
                        if (j2 > 0) {
                            i = (int) ((j * 100) / j2);
                            if (i > 99) {
                                i = 99;
                            }
                        } else {
                            i = 1;
                        }
                        Message messageObtainMessage = updateHelper.LJ.obtainMessage(5);
                        messageObtainMessage.arg1 = i;
                        sendMessage(messageObtainMessage);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public C120K(UpdateHelper updateHelper) {
        this.v = updateHelper;
    }
}
