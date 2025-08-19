package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.interfaze.IWsService;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.14Z9, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14Z9 extends AbstractC20330114a0 implements C14ZF, InterfaceC1095220eUv {
    public final Object b;
    public boolean c;
    public final IWsService d;
    public final LinkedBlockingQueue<WsChannelMsg> e;
    public final C14ZD f;
    public final boolean g;
    public final boolean h;

    @Override // X.C14ZD
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC20330114a0
    public final int LJLJJLL() {
        return 1;
    }

    @Override // X.InterfaceC1095220eUv
    public final void LJJJIL() {
        try {
            this.e.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ne.WsMsgSenderV4", "onReceiveWsMsg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C14ZF
    public final void LJJIIZI(boolean z) {
        if (z) {
            synchronized (this.b) {
                C20332614aP.LIZJ("[SendMsgV4] notify ws connected");
                this.b.notifyAll();
            }
        }
    }

    @Override // X.C14ZD
    public final void LJIILJJIL(C14Z7 c14z7) {
        if (c14z7.LIZJ) {
            this.f.LJIILJJIL(c14z7);
            return;
        }
        BsyncProtocol bsyncProtocol = c14z7.LIZ;
        if (bsyncProtocol == null) {
            C20332614aP.LIZIZ("[SendMsgV4] msg is null ,not send");
            return;
        }
        int iIntValue = C20330414a3.LIZ(bsyncProtocol).intValue();
        WsChannelMsg wsChannelMsgLJIIJ = ((C14ZB) C0HKM.LIZ(C14ZB.class)).LJIIJ(this.a, c14z7.LIZ);
        if (wsChannelMsgLJIIJ == null) {
            C20332614aP.LIZIZ("[SendMsgV4] convert msg error, not send");
            return;
        }
        if (this.g && !this.h) {
            if (c14z7.LIZIZ) {
                C14Z7 c14z72 = new C14Z7();
                c14z72.LIZ = c14z7.LIZ;
                c14z72.LIZIZ = false;
                c14z72.LIZLLL = c14z7.LIZLLL;
                c14z72.LJ = c14z7.LJ;
                this.f.LJIILJJIL(c14z72);
                return;
            }
            return;
        }
        int i = 1;
        if (this.d.isConnect()) {
            this.c = false;
            this.d.send(wsChannelMsgLJIIJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SendMsgV4] send msg to ws ");
            sb.append(C14Z5.LJJIIZI(c14z7.LIZ));
            C20332614aP.LIZJ(StringBuilderCache.release(sb));
        } else {
            try {
                synchronized (this.b) {
                    if (this.c && c14z7.LIZIZ) {
                        C20332614aP.LIZJ("[SendMsgV4] ws not connect, but waiting timeout, so not sleep");
                    } else {
                        C20332614aP.LIZJ("[SendMsgV4] ws not connect, sleep...");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.b.wait(5000L);
                        if (System.currentTimeMillis() - jCurrentTimeMillis >= 5000) {
                            this.c = true;
                        }
                    }
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.sy.v4.ne.WsMsgSenderV4", "sen", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            boolean zIsConnect = this.d.isConnect();
            boolean zLJJLIIIJILLIZJL = ((C14ZC) C0HKM.LIZ(C14ZC.class)).LJJLIIIJILLIZJL(this.a);
            if (zIsConnect) {
                this.d.send(wsChannelMsgLJIIJ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[SendMsgV4] send msg to ws again ");
                sb2.append(C14Z5.LJJIIZI(c14z7.LIZ));
                C20332614aP.LIZJ(StringBuilderCache.release(sb2));
            } else {
                if (c14z7.LIZIZ && zLJJLIIIJILLIZJL) {
                    C14Z7 c14z73 = new C14Z7();
                    c14z73.LIZ = c14z7.LIZ;
                    c14z73.LIZIZ = false;
                    c14z73.LIZLLL = c14z7.LIZLLL;
                    c14z73.LJ = c14z7.LJ;
                    this.f.LJIILJJIL(c14z73);
                    C20332614aP.LIZJ("[SendMsgV4] ws not connect, fallback to http...");
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[SendMsgV4] send payload failed with ws ");
                    sb3.append(C14Z5.LJJIIZI(c14z7.LIZ));
                    sb3.append(", throw it");
                    C20332614aP.LIZIZ(StringBuilderCache.release(sb3));
                }
                if (!zIsConnect) {
                    if (c14z7.LIZIZ && ((C14ZC) C0HKM.LIZ(C14ZC.class)).LJJLIIIJILLIZJL(this.a)) {
                        return;
                    } else {
                        i = zLJJLIIIJILLIZJL ? 2 : 3;
                    }
                }
            }
        }
        LJLJLJ(c14z7, i, iIntValue, this.d.isConnect());
        LJLJL(c14z7);
    }

    public C14Z9(Context context, C14Z6 c14z6) {
        super(context);
        this.b = new Object();
        this.e = new LinkedBlockingQueue<>();
        this.d = ((C14TW) C0HKM.LIZ(C14TW.class)).config().LIZJ;
        this.f = c14z6;
        this.g = ((C14TW) C0HKM.LIZ(C14TW.class)).config().LJIIL;
        this.h = C0H7W.LJII(context);
        ((C14T1) C0HKM.LIZ(C14T1.class)).LJLIL(this);
        ((InterfaceC1095230eUw) C0HKM.LIZ(InterfaceC1095230eUw.class)).LJIIL(this);
    }
}
