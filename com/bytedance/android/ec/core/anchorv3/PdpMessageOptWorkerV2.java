package com.bytedance.android.ec.core.anchorv3;

import X.C345080DXz;
import X.ChoreographerFrameCallbackC346500DbR;
import android.os.Message;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOptWorkerV2;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpMessageOptWorkerV2 extends BasePdpMessageOptWorker {
    public final boolean LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public volatile boolean LJIILJJIL;
    public Message LJIILL;
    public Long LJIILLIIL;
    public final PdpMessageOptImageHelper LJIILIIL = new PdpMessageOptImageHelper();
    public final ChoreographerFrameCallbackC346500DbR LJIIZILJ = new Choreographer.FrameCallback() { // from class: X.0DbR
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            PdpMessageOptWorkerV2 pdpMessageOptWorkerV2 = this.a;
            pdpMessageOptWorkerV2.LIZLLL = false;
            int i = pdpMessageOptWorkerV2.LJIIJ;
            if (i >= 3) {
                pdpMessageOptWorkerV2.LJIIL++;
            }
            if (pdpMessageOptWorkerV2.LJIIJJI && i > 1) {
                pdpMessageOptWorkerV2.LJIIIZ();
            }
            boolean z = PdpMessageOpt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doFrame count=");
            sb.append(this.a.LJIIL);
            PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
        }
    };

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LIZIZ() {
        boolean zLIZJ;
        boolean z = PdpMessageOpt.LIZ;
        this.LJIIJ = 1;
        Boolean boolLIZJ = PdpMessageOpt.LIZIZ.LIZJ();
        if (boolLIZJ != null) {
            zLIZJ = boolLIZJ.booleanValue();
        } else {
            zLIZJ = PdpMessageOpt.LIZJ();
        }
        if (zLIZJ) {
            LJFF();
            LJIIIZ();
        }
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LJI() throws IllegalAccessException, IllegalArgumentException {
        this.LJIIJJI = true;
        if (this.LJIIIZ && PdpMessageOpt.LIZJ() && this.LJIIJJI) {
            LJII();
        }
    }

    public final void LJIIIZ() {
        Choreographer.getInstance().removeFrameCallback(this.LJIIZILJ);
        Choreographer.getInstance().postFrameCallback(this.LJIIZILJ);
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
        PdpMessageOptImageHelper pdpMessageOptImageHelper = this.LJIILIIL;
        pdpMessageOptImageHelper.LIZ = Boolean.FALSE;
        pdpMessageOptImageHelper.LIZIZ();
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LIZLLL(new Runnable() { // from class: X.0DbQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Choreographer.getInstance().removeFrameCallback(this.a.LJIIZILJ);
                Iterator it = ((ArrayList) this.a.LJ).iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Boolean.FALSE);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f8 A[EXC_TOP_SPLITTER, PHI: r1
      0x00f8: PHI (r1v4 android.os.Message) = (r1v3 android.os.Message), (r1v0 android.os.Message) binds: [B:40:0x00b8, B:37:0x00b1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.anchorv3.PdpMessageOptWorkerV2.LIZLLL():void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0DbR] */
    public PdpMessageOptWorkerV2(boolean z) {
        this.LJIIIZ = z;
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LIZ(Object controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (this.LJIIJJI && this.LJIILJJIL) {
            PdpMessageOptImageHelper pdpMessageOptImageHelper = this.LJIILIIL;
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
        if (this.LJIIJ >= 3) {
            return;
        }
        boolean z2 = PdpMessageOpt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onFirstFrame fromPreload=");
        sb.append(z);
        PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
        if (z) {
            this.LJIIJ = 2;
        } else {
            this.LJIIJ = 3;
        }
        LJIIIZ();
        LJII();
    }

    @Override // com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker
    public final void LJ(boolean z) {
        boolean z2 = PdpMessageOpt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call onSubmitData fromPreload=");
        sb.append(z);
        PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
        PdpMessageOptImageHelper pdpMessageOptImageHelper = this.LJIILIIL;
        if (pdpMessageOptImageHelper.LIZ == null) {
            pdpMessageOptImageHelper.LIZ = Boolean.TRUE;
        }
        this.LJIILJJIL = true;
    }
}
