package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Am2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276630Am2 {
    public Runnable LIZ;
    public String LIZIZ;
    public final RunnableC276640Am3 LIZJ = new Runnable() { // from class: X.0Am3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.LIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timeout mShowInteractionTask=");
                sb.append(this.a.LIZ);
                sb.append(" mIdentify=");
                sb.append(this.a.LIZIZ);
                ALogger.i("InteractionShowScheduler", StringBuilderCache.release(sb));
                this.a.LJFF();
            }
        }
    };
    public int LIZLLL = 0;
    public boolean LJ = false;

    public final void LIZLLL() {
        this.LJ = true;
        LIZ();
    }

    public final void LJFF() {
        if (this.LIZ != null) {
            C275650AkS c275650AkS = C275650AkS.LIZ;
            if (c275650AkS.getValue().LIZLLL) {
                GlobalHandler.LIZLLL(this.LIZ);
            } else if (c275650AkS.getValue().LIZJ) {
                GlobalHandler.insertFrontQueueHighPriority(this.LIZIZ, this.LIZ);
            } else {
                this.LIZ.run();
            }
        }
        this.LIZ = null;
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZJ);
        this.LIZLLL = 0;
        this.LJ = false;
    }

    public final void LIZ() {
        if (this.LIZ == null) {
            return;
        }
        int i = C275650AkS.LIZ.getValue().LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && this.LJ && this.LIZLLL == 0) {
                        LJFF();
                        return;
                    }
                    return;
                }
                if (this.LIZLLL != 0) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("idle mShowInteractionTask=");
                sb.append(this.LIZ);
                sb.append(" mIdentify=");
                sb.append(this.LIZIZ);
                ALogger.i("InteractionShowScheduler", StringBuilderCache.release(sb));
                LJFF();
                return;
            }
            if (!this.LJ) {
                return;
            }
            LJFF();
            return;
        }
        LJFF();
    }

    public final void LIZJ() {
        if (C275650AkS.LIZ.getValue().LIZJ && this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeCallbacks mShowInteractionTask=");
            sb.append(this.LIZ);
            sb.append(" mIdentify=");
            sb.append(this.LIZIZ);
            ALogger.i("InteractionShowScheduler", StringBuilderCache.release(sb));
            GlobalHandler.removeCallbacks(this.LIZIZ, this.LIZ);
        }
        this.LIZ = null;
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZJ);
        this.LIZLLL = 0;
        this.LJ = false;
    }

    public final void LJ(int i) {
        this.LIZLLL = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateChanged mState=");
        sb.append(this.LIZLLL);
        ALogger.i("InteractionShowScheduler", StringBuilderCache.release(sb));
        LIZ();
    }

    public final void LIZIZ(Runnable runnable, String str) {
        this.LIZ = runnable;
        this.LIZIZ = str;
        LIZ();
        if (this.LIZ != null) {
            GlobalHandler.LIZIZ().postDelayed(this.LIZJ, C275650AkS.LIZ.getValue().LIZIZ);
        }
    }
}
