package X;

import X.C1EAB;
import android.content.Context;
import android.database.ContentObserver;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.1EAA, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EAA<D> {
    public int LIZ;
    public C1EAF<D> LIZIZ;
    public final Context LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF = true;
    public boolean LJI;
    public boolean LJII;

    public void LIZJ() {
        throw null;
    }

    public void LIZIZ() {
        if (this.LIZLLL) {
            C1EAB c1eab = (C1EAB) this;
            c1eab.LIZ();
            c1eab.LJIIIZ = new C1EAB.a();
            c1eab.LJ();
            return;
        }
        this.LJI = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        C1262260iqL.LIZ(sb, this);
        sb.append(" id=");
        sb.append(this.LIZ);
        sb.append("}");
        return sb.toString();
    }

    public final void LIZ() {
        C1EAB c1eab = (C1EAB) this;
        if (c1eab.LJIIIZ != null) {
            if (!c1eab.LIZLLL) {
                c1eab.LJI = true;
            }
            if (c1eab.LJIIJ != null) {
                c1eab.LJIIIZ.getClass();
                c1eab.LJIIIZ = null;
                return;
            }
            c1eab.LJIIIZ.getClass();
            C1EAB<D>.a aVar = c1eab.LJIIIZ;
            aVar.d.set(true);
            if (aVar.b.cancel(false)) {
                c1eab.LJIIJ = c1eab.LJIIIZ;
                c1eab.LIZLLL();
            }
            c1eab.LJIIIZ = null;
        }
    }

    /* renamed from: X.1EAA$a */
    /* loaded from: classes43.dex */
    public final class a extends ContentObserver {
        public AsyncContext _async_context;

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        public a() {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "Loader$ForceLoadContentObserver_<init>");
            super(transmitHandler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C1EAA.this.LIZIZ();
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    }

    public C1EAA(Context context) {
        this.LIZJ = context.getApplicationContext();
    }
}
