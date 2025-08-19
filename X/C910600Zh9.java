package X;

import android.os.Handler;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Zh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910600Zh9 {
    public ILivePlayerClient LIZ;
    public boolean LIZIZ;
    public final RunnableC910590Zh8 LIZJ = new Runnable() { // from class: X.0Zh8
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ILivePlayerClient iLivePlayerClient = this.a.LIZ;
            if (iLivePlayerClient != null && iLivePlayerClient.isSrUsed()) {
                this.a.LIZ.setDsr(false);
                this.a.LIZIZ = true;
            }
        }
    };

    public final void LIZ(ILivePlayerClient iLivePlayerClient) {
        C910610ZhA c910610ZhA = C910610ZhA.LIZ;
        if (c910610ZhA.getValue().mEnable && iLivePlayerClient != null) {
            this.LIZ = iLivePlayerClient;
            this.LIZIZ = false;
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZJ);
            Handler handlerLIZIZ = GlobalHandler.LIZIZ();
            RunnableC910590Zh8 runnableC910590Zh8 = this.LIZJ;
            long j = c910610ZhA.getValue().mDelay;
            if (j <= 0) {
                j = 0;
            }
            handlerLIZIZ.postDelayed(runnableC910590Zh8, j);
        }
    }

    public final void LIZIZ(boolean z) {
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZJ);
        if (this.LIZ != null && this.LIZIZ && z && C910610ZhA.LIZ.getValue().mExitRestore) {
            this.LIZ.setDsr(true);
        }
        this.LIZIZ = false;
        this.LIZ = null;
    }
}
