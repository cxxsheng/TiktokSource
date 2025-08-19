package X;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapp.mvp.TTAppbrandView;

/* renamed from: X.0Io5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481740Io5 implements Handler.Callback {
    public volatile BdpHandler a;
    public int b;
    public int c;
    public TTAppbrandView d;
    public volatile boolean e;
    public final C481820IoD[] f;
    public long g = -1;

    public C481740Io5() {
        C481910IoM[] c481910IoMArr = (C481910IoM[]) C481760Io7.LIZ.toArray(new C481910IoM[0]);
        this.f = new C481820IoD[c481910IoMArr.length];
        for (int i = 0; i < c481910IoMArr.length; i++) {
            this.f[i] = new C481820IoD(c481910IoMArr[i]);
        }
        C481820IoD c481820IoD = this.f[C481760Io7.LIZIZ];
        c481820IoD.LIZLLL = true;
        c481820IoD.LJ = SystemClock.elapsedRealtime();
    }

    public final synchronized void LIZ(int i) {
        C481820IoD c481820IoD = this.f[i];
        if (c481820IoD.LJ < 0) {
            c481820IoD.LJ = SystemClock.elapsedRealtime();
        }
        C481820IoD c481820IoD2 = this.f[i];
        if (!c481820IoD2.LIZLLL) {
            c481820IoD2.LIZLLL = true;
            this.c += c481820IoD2.LIZIZ;
            if (!this.e && this.a != null && this.a != null) {
                this.a.obtainMessage(1001).sendToTarget();
            }
        }
        BdpLogger.i("LaunchProgress", "updateStatus", this.f[i].LIZJ, " progress", Integer.valueOf(this.c));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean z;
        try {
            StackCarrier.replay(message);
            if (message.what == 1001) {
                QmiHandler.removeMessages2(this.a, 1001);
                int i = this.b;
                int i2 = this.c;
                if (i < i2) {
                    this.b = Math.min(i + ((i2 - i) / 5) + 2, i2);
                    TTAppbrandView tTAppbrandView = this.d;
                    if (!this.e && tTAppbrandView != null) {
                        tTAppbrandView.onProgressChanged(this.b);
                    }
                    this.a.sendEmptyMessageDelayed(1001, 40L);
                }
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            StackCarrier.restore();
        }
    }
}
