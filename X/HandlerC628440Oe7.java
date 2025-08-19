package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Oe7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class HandlerC628440Oe7 extends TransmitHandler {
    public boolean r;
    public final /* synthetic */ C628500OeD s;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        C1767280vyt c1767280vyt = this.s.j;
        if (this.r && 58924 == message.what && c1767280vyt != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final C628500OeD c628500OeD = this.s;
            long j = c628500OeD.F;
            long j2 = 6000;
            if (jCurrentTimeMillis - j >= 5500) {
                int iLJ = c1767280vyt.LJ(new InterfaceC629670Og6() { // from class: X.0Oe6
                    @Override // X.InterfaceC629670Og6
                    public final void getCurrentISO(int i) {
                        C628500OeD c628500OeD2 = c628500OeD;
                        c628500OeD2.H2 = i;
                        c628500OeD2.F = System.currentTimeMillis();
                    }
                });
                if (iLJ > 0) {
                    C628500OeD c628500OeD2 = this.s;
                    c628500OeD2.H2 = iLJ;
                    c628500OeD2.F = System.currentTimeMillis();
                }
            } else {
                j2 = (j + 6000) - jCurrentTimeMillis;
            }
            if (this.r) {
                QmiHandler.removeMessages2(this, 58924);
                sendMessageDelayed(obtainMessage(58924), j2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC628440Oe7(C628840Oel c628840Oel, Looper looper) {
        super(looper);
        this.s = c628840Oel;
    }
}
