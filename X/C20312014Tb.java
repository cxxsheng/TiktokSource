package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.v4.compensate.RotationV4;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.14Tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20312014Tb implements InterfaceC20312114Tc, Handler.Callback {
    public final C14T5 a = new C14T7<Handler>() { // from class: X.14T5
        @Override // X.C14T7
        public final Handler LIZ(Object[] objArr) {
            TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get(), this.LIZIZ);
            QmiHandler.setName2(transmitHandler, "WsFirstCompensatorV4$1_create");
            return transmitHandler;
        }
    };
    public final Configuration b;
    public final InterfaceC20312414Tf c;
    public final InterfaceC20315814Un d;
    public InterfaceC20329814Zx e;
    public InterfaceC20312114Tc f;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // X.InterfaceC20312114Tc
    public final void LJFF() {
        InterfaceC20312114Tc interfaceC20312114Tc = this.f;
        if (interfaceC20312114Tc != null) {
            interfaceC20312114Tc.LJFF();
        }
    }

    @Override // X.InterfaceC20327414Yz
    public final int LIZ() {
        InterfaceC20312114Tc interfaceC20312114Tc = this.f;
        if (interfaceC20312114Tc == null) {
            return 0;
        }
        if (interfaceC20312114Tc instanceof C20336614b3) {
            return 1;
        }
        return 2;
    }

    @Override // X.InterfaceC20312114Tc
    public final void destroy() {
        C20332614aP.LIZJ("[CompensatorV4] WsFirstCompensator destroy");
        QmiHandler.removeCallbacksAndMessages2(LIZIZ(new Object[0]), null);
        InterfaceC20312114Tc interfaceC20312114Tc = this.f;
        if (interfaceC20312114Tc != null) {
            interfaceC20312114Tc.destroy();
        }
    }

    @Override // X.InterfaceC20312114Tc
    public final void LIZJ(BsyncProtocol bsyncProtocol) {
        InterfaceC20312114Tc interfaceC20312114Tc = this.f;
        if (interfaceC20312114Tc != null) {
            interfaceC20312114Tc.LIZJ(bsyncProtocol);
        }
    }

    @Override // X.InterfaceC20312114Tc
    public final void LJ(InterfaceC20329814Zx interfaceC20329814Zx, boolean z) {
        this.e = interfaceC20329814Zx;
        InterfaceC20312114Tc interfaceC20312114Tc = this.f;
        if (interfaceC20312114Tc != null) {
            interfaceC20312114Tc.LJ(interfaceC20329814Zx, z);
        }
    }

    @Override // X.InterfaceC20312114Tc
    public final void LIZLLL(InterfaceC20329814Zx interfaceC20329814Zx, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CompensatorV4] WsFirst start readyToPoll = ");
        sb.append(z);
        C20332614aP.LIZJ(StringBuilderCache.release(sb));
        this.e = interfaceC20329814Zx;
        if (this.b.LIZJ.isConnect()) {
            final InterfaceC20312414Tf interfaceC20312414Tf = this.c;
            final C14T5 c14t5 = this.a;
            final InterfaceC20315814Un interfaceC20315814Un = this.d;
            this.f = new InterfaceC20312114Tc(interfaceC20312414Tf, c14t5, interfaceC20315814Un) { // from class: X.14b3
                public final InterfaceC20312414Tf a;
                public final C14T7<Handler> b;
                public final InterfaceC20315814Un c;
                public RotationV4 d;
                public InterfaceC20329814Zx e;

                @Override // X.InterfaceC20327414Yz
                public final int LIZ() {
                    return 1;
                }

                @Override // X.InterfaceC20312114Tc
                public final void destroy() {
                    C20332614aP.LIZJ("[CompensatorV4] WsConnectedCompensator destroy");
                    RotationV4 rotationV4 = this.d;
                    if (rotationV4 != null) {
                        rotationV4.LIZ();
                    }
                }

                @Override // X.InterfaceC20312114Tc
                public final void LJFF() {
                    RotationV4 rotationV4 = this.d;
                    if (rotationV4 == null || rotationV4.LIZJ() == 1) {
                        RotationV4 rotationV42 = this.d;
                        if (rotationV42 != null) {
                            rotationV42.LIZ();
                        }
                        C20336814b5 c20336814b5 = new C20336814b5();
                        c20336814b5.LIZ = this.e.LJIIIZ();
                        c20336814b5.LIZIZ = this.e.LJIIIZ();
                        C20336314b0 c20336314b0 = new C20336314b0(this.a, this.c, this.b, c20336814b5);
                        this.d = c20336314b0;
                        c20336314b0.LJ();
                    }
                }

                @Override // X.InterfaceC20312114Tc
                public final void LIZJ(BsyncProtocol bsyncProtocol) {
                    RotationV4 rotationV4 = this.d;
                    if (rotationV4 != null) {
                        rotationV4.LJFF(bsyncProtocol);
                    }
                }

                @Override // X.InterfaceC20312114Tc
                public final void LJ(InterfaceC20329814Zx interfaceC20329814Zx2, boolean z2) {
                    int iLJIIJJI;
                    int iLJIIJJI2;
                    this.e = interfaceC20329814Zx2;
                    C20336814b5 c20336814b5 = new C20336814b5();
                    if (z2) {
                        iLJIIJJI = interfaceC20329814Zx2.LJIIIZ();
                    } else {
                        iLJIIJJI = interfaceC20329814Zx2.LJIIJJI();
                    }
                    c20336814b5.LIZ = iLJIIJJI;
                    if (z2) {
                        iLJIIJJI2 = interfaceC20329814Zx2.LJIIIZ();
                    } else {
                        iLJIIJJI2 = interfaceC20329814Zx2.LJIIJJI();
                    }
                    c20336814b5.LIZIZ = iLJIIJJI2;
                    this.d.LJ = c20336814b5;
                }

                @Override // X.InterfaceC20312114Tc
                public final void LIZLLL(InterfaceC20329814Zx interfaceC20329814Zx2, boolean z2) {
                    int iSync;
                    int iLJIIJJI;
                    RotationV4 c20336414b1;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[CompensatorV4] WsConnectedCompensator start readyToPoll = ");
                    sb2.append(z2);
                    C20332614aP.LIZJ(StringBuilderCache.release(sb2));
                    this.e = interfaceC20329814Zx2;
                    C20336814b5 c20336814b5 = new C20336814b5();
                    if (z2) {
                        iSync = interfaceC20329814Zx2.poll();
                    } else {
                        iSync = interfaceC20329814Zx2.sync();
                    }
                    c20336814b5.LIZ = iSync;
                    if (z2) {
                        iLJIIJJI = interfaceC20329814Zx2.LJIIIZ();
                    } else {
                        iLJIIJJI = interfaceC20329814Zx2.LJIIJJI();
                    }
                    c20336814b5.LIZIZ = iLJIIJJI;
                    if (z2) {
                        c20336414b1 = new C20336314b0(this.a, this.c, this.b, c20336814b5);
                    } else {
                        c20336414b1 = new C20336414b1(this.a, this.c, this.b, c20336814b5);
                    }
                    this.d = c20336414b1;
                    c20336414b1.LJ();
                }

                {
                    this.a = interfaceC20312414Tf;
                    this.b = c14t5;
                    this.c = interfaceC20315814Un;
                }
            };
        } else {
            this.f = new C20336514b2(this.c, this.a, this.d, true, false);
        }
        InterfaceC20312114Tc interfaceC20312114Tc = this.f;
        this.f = interfaceC20312114Tc;
        interfaceC20312114Tc.LIZLLL(interfaceC20329814Zx, z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14T5] */
    public C20312014Tb(InterfaceC20312414Tf interfaceC20312414Tf, C20336114ay c20336114ay, Configuration configuration) {
        this.c = interfaceC20312414Tf;
        this.d = c20336114ay;
        this.b = configuration;
    }
}
