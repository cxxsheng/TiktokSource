package X;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOptImageHelper;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0DbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346450DbM extends BasePdpMessageOptWorker {
    public static int LJIJI = 16;
    public final boolean LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public Long LJIILJJIL;
    public int LJIILL;
    public volatile boolean LJIIZILJ;
    public final PdpMessageOptImageHelper LJIILLIIL = new PdpMessageOptImageHelper();
    public final ChoreographerFrameCallbackC346460DbN LJIJ = new Choreographer.FrameCallback() { // from class: X.0DbN
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            if (!this.a.LJIIJJI) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.a.LJIILJJIL;
            if (l != null) {
                long jLongValue = jCurrentTimeMillis - l.longValue();
                if (8 <= jLongValue && jLongValue < C346450DbM.LJIJI) {
                    C346450DbM.LJIJI = (int) jLongValue;
                }
            }
            this.a.LJIILJJIL = Long.valueOf(jCurrentTimeMillis);
            C346450DbM c346450DbM = this.a;
            int i = c346450DbM.LJIIL + 1;
            c346450DbM.LJIIL = i;
            if (i >= 3) {
                if (c346450DbM.LJIILIIL) {
                    c346450DbM.LJIILL = 0;
                } else {
                    c346450DbM.LJIILL++;
                }
            }
            c346450DbM.LJIILIIL = false;
            c346450DbM.LIZLLL = false;
            Choreographer.getInstance().postFrameCallback(c346450DbM.LJIJ);
            boolean z = PdpMessageOpt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doFrame count=");
            sb.append(this.a.LJIIL);
            sb.append(" duration=");
            sb.append(C346450DbM.LJIJI);
            PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
        }
    };

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LJI() {
        this.LJIIJJI = true;
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LIZIZ() {
        boolean z = PdpMessageOpt.LIZ;
        this.LJIIJ = 1;
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LJIIIIZZ() {
        if (!this.LJIIJJI) {
            return;
        }
        boolean z = PdpMessageOpt.LIZ;
        if (this.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(this.LIZIZ);
        }
        this.LIZ = false;
        this.LJIIJJI = false;
        PdpMessageOptImageHelper pdpMessageOptImageHelper = this.LJIILLIIL;
        pdpMessageOptImageHelper.LIZ = Boolean.FALSE;
        pdpMessageOptImageHelper.LIZIZ();
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZLLL(new Runnable() { // from class: X.0DbP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Choreographer.getInstance().removeFrameCallback(this.a.LJIJ);
                Iterator it = ((ArrayList) this.a.LJ).iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Boolean.FALSE);
                }
            }
        });
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LIZLLL() {
        MessageQueue queue;
        Message messageLIZIZ;
        int i;
        Object objLIZ;
        String name;
        int i2;
        boolean z;
        long jLongValue;
        if (this.LJIIJ == 2) {
            long jLongValue2 = 0;
            boolean z2 = true;
            if (!this.LIZLLL) {
                if (!this.LJIILIIL && !this.LJIILLIIL.LIZ()) {
                    z = false;
                } else {
                    z = true;
                }
                this.LJIILIIL = z;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.LJIILJJIL;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long j = jCurrentTimeMillis - jLongValue;
                if (this.LJIIL < 3) {
                    if (j >= LJIJI || this.LJIILLIIL.LIZ()) {
                        this.LJIILLIIL.LIZIZ();
                        LJFF();
                    }
                } else if (j >= LJIJI && this.LJIILLIIL.LIZ()) {
                    this.LJIILLIIL.LIZIZ();
                    LJFF();
                }
            }
            if (PdpMessageOpt.LIZIZ.LIZ() && this.LJIIIZ && this.LJIIL < 3 && !this.LIZLLL && (queue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue()) != null && (messageLIZIZ = C346470DbO.LIZIZ(queue)) != null && ((i = Build.VERSION.SDK_INT) >= 28 ? !(i >= 35 || messageLIZIZ.what != 159 || (objLIZ = C346470DbO.LIZ(messageLIZIZ)) == null || (name = objLIZ.getClass().getName()) == null || !StringsKt__StringsJVMKt.endsWith$default(name, "StopActivityItem", false, 2, null)) : !((i2 = messageLIZIZ.what) != 103 && i2 != 104))) {
                Handler target = messageLIZIZ.getTarget();
                if (target != null) {
                    Message messageObtain = Message.obtain(messageLIZIZ);
                    QmiHandler.removeMessages2(target, messageLIZIZ.what, messageLIZIZ.obj);
                    target.sendMessage(messageObtain);
                }
            } else {
                z2 = false;
            }
            if (PdpMessageOpt.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call monitorMessage state=FIRST_FRAME delayStop=");
                sb.append(z2);
                sb.append(" noFrescoMsgFrameCount=");
                sb.append(this.LJIILL);
                sb.append(" hasPendingFrescoMessage=");
                sb.append(this.LJIILIIL);
                sb.append(" frameCount=");
                sb.append(this.LJIIL);
                sb.append(" hasScheduledForceDoFrame=");
                sb.append(this.LIZLLL);
                sb.append(" duration=");
                sb.append(LJIJI);
                sb.append(" diff=");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Long l2 = this.LJIILJJIL;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                sb.append(jCurrentTimeMillis2 - jLongValue2);
                PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
            }
            if (this.LJIIL >= 10 || this.LJIILL >= 3) {
                LJIIIIZZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0DbN] */
    public C346450DbM(boolean z) {
        this.LJIIIZ = z;
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LIZ(Object controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (this.LJIIJJI && this.LJIIZILJ) {
            PdpMessageOptImageHelper pdpMessageOptImageHelper = this.LJIILLIIL;
            pdpMessageOptImageHelper.getClass();
            try {
                C345080DXz.LIZ(controller, pdpMessageOptImageHelper.LIZLLL);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.pdp31", "chafre4exe2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LIZJ(boolean z) throws IllegalAccessException, IllegalArgumentException {
        if (this.LJIIJ >= 2) {
            return;
        }
        boolean z2 = PdpMessageOpt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onFirstFrame fromPreload=");
        sb.append(z);
        PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
        if (z) {
            return;
        }
        this.LJIIJ = 2;
        Choreographer.getInstance().postFrameCallback(this.LJIJ);
        if (this.LJIIJJI) {
            LJII();
        }
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LJ(boolean z) {
        boolean z2 = PdpMessageOpt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onSubmitData fromPreload=");
        sb.append(z);
        PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
        if (!z) {
            PdpMessageOptImageHelper pdpMessageOptImageHelper = this.LJIILLIIL;
            if (pdpMessageOptImageHelper.LIZ == null) {
                pdpMessageOptImageHelper.LIZ = Boolean.TRUE;
            }
        }
        this.LJIIZILJ = true;
    }
}
