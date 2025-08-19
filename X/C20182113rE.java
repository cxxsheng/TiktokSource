package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20182113rE extends AbstractC20181913rC {
    public final String LIZJ;
    public final String LIZLLL;
    public PthreadTimer LJ;
    public int LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // X.AbstractC20181913rC
    public final void LIZIZ() {
        this.LJII = true;
        InterfaceC1322410kPM interfaceC1322410kPM = this.LIZIZ;
        if (interfaceC1322410kPM != null) {
            interfaceC1322410kPM.LJJIFFI();
        }
    }

    @Override // X.AbstractC20181913rC
    public final void LIZJ() {
        PthreadTimer pthreadTimer = this.LJ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        this.LJ = null;
        this.LJFF = -1;
        this.LJI = false;
        this.LJII = true;
    }

    @Override // X.AbstractC20181913rC
    public final void LIZLLL() {
        this.LJII = false;
        if (this.LJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle_task_");
            sb.append(this.LIZLLL);
            PthreadTimer pthreadTimer = new PthreadTimer(StringBuilderCache.release(sb));
            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.13rD
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    C20182113rE c20182113rE = this.b;
                    if (!c20182113rE.LJI && !c20182113rE.LJII) {
                        int i = c20182113rE.LJFF + 1;
                        c20182113rE.LJFF = i;
                        InterfaceC20181813rB interfaceC20181813rB = c20182113rE.LIZ;
                        if (interfaceC20181813rB != null) {
                            String str = c20182113rE.LIZJ;
                            String strSubstring = str.substring(0, Math.min(i + 1, str.length()));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            interfaceC20181813rB.LIZ(strSubstring);
                        }
                        C20182113rE c20182113rE2 = this.b;
                        if (c20182113rE2.LJFF >= c20182113rE2.LIZJ.length() - 1) {
                            C20182113rE c20182113rE3 = this.b;
                            PthreadTimer pthreadTimer2 = c20182113rE3.LJ;
                            if (pthreadTimer2 != null) {
                                pthreadTimer2.cancel();
                            }
                            c20182113rE3.LJI = true;
                            c20182113rE3.LJII = true;
                        }
                    }
                }
            }, 0L, 50L);
            this.LJ = pthreadTimer;
            InterfaceC1322410kPM interfaceC1322410kPM = this.LIZIZ;
            if (interfaceC1322410kPM != null) {
                interfaceC1322410kPM.LJ();
            }
        }
        InterfaceC1322410kPM interfaceC1322410kPM2 = this.LIZIZ;
        if (interfaceC1322410kPM2 != null) {
            interfaceC1322410kPM2.LJJIJIL();
        }
    }

    public C20182113rE(String text, String id) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZJ = text;
        this.LIZLLL = id;
        this.LJFF = -1;
        this.LJII = true;
    }
}
