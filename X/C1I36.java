package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.1I36, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1I36 implements InterfaceC19850612er, WeakHandler.IHandler {
    public final C1I35 a;
    public final C1I3A b;
    public final WeakHandler c;

    @Override // X.InterfaceC19850612er
    public final void LIZJ() {
        C1I3A c1i3a = this.b;
        if (c1i3a != null) {
            c1i3a.LIZJ(1);
            C1I35 c1i35 = this.a;
            if (c1i35 != null) {
                C1I3A c1i3a2 = this.b;
                C1I3S c1i3s = c1i3a2.b.LJIILIIL;
                long j = c1i3s.LIZIZ;
                long j2 = 0;
                if (j != 0) {
                    j2 = (int) ((c1i3s.LIZ * 100) / j);
                }
                String strLIZ = c1i3a2.LIZ();
                int i = (int) j2;
                C1I3S c1i3s2 = this.b.b.LJIILIIL;
                ((C1I33) c1i35).LIZJ(strLIZ, i, 0.0f, c1i3s2.LIZ, c1i3s2.LIZIZ);
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C1I3A c1i3a;
        C1I3C c1i3c;
        if (message.what == 110 && (c1i3a = this.b) != null && (c1i3c = c1i3a.b) != null) {
            C1I3S c1i3s = c1i3c.LJIILIIL;
            System.currentTimeMillis();
            c1i3s.getClass();
            this.b.LIZJ(5);
            C1I35 c1i35 = this.a;
            if (c1i35 != null) {
                ((C1I33) c1i35).LIZIZ(((Long) message.obj).longValue(), this.b.LIZ());
            }
        }
    }

    public C1I36(C1I3A c1i3a, C1I35 c1i35) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "CallbackAdapter_<init>_mHandler");
        this.c = weakHandler;
        this.a = c1i35;
        this.b = c1i3a;
    }

    @Override // X.InterfaceC19850612er
    public final void LJ(long j, long j2, int i, float f) {
        C1I3A c1i3a = this.b;
        if (c1i3a != null) {
            int i2 = c1i3a.e;
            if (i2 == 3 || i2 == 1) {
                c1i3a.LIZJ(1);
                C1I3A c1i3a2 = this.b;
                C1I3C c1i3c = c1i3a2.b;
                if (c1i3c != null) {
                    c1i3c.LJIILIIL.LIZ = j2;
                }
                C1I35 c1i35 = this.a;
                if (c1i35 != null) {
                    ((C1I33) c1i35).LIZJ(c1i3a2.LIZ(), i, f, j2, j);
                }
            }
        }
    }
}
