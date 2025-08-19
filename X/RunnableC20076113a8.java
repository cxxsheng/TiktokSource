package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20076113a8 implements InterfaceC20087513by, Runnable {
    public static int f;
    public CallbackRunnable _d_p;
    public final AnonymousClass0252 a;
    public final Boolean b;
    public final boolean c;
    public final CopyOnWriteArrayList<InterfaceC20097813dd> d;
    public boolean e;

    @Override // X.InterfaceC20087513by
    public final boolean isIdle() {
        return this.d.isEmpty();
    }

    @Override // X.InterfaceC20087513by
    public final void sleep() {
        if (!this.e) {
            this.e = true;
        }
    }

    @Override // X.InterfaceC20087513by
    public final void LIZIZ() {
        if (this.e) {
            this.e = false;
            if (this.b.booleanValue()) {
                if (this.c) {
                    QmiHandler.postAtFrontOfQueue2(this.a, this);
                    return;
                } else {
                    this.a.post(this);
                    return;
                }
            }
            final ArrayList arrayList = new ArrayList(this.d);
            this.a.post(new Runnable() { // from class: X.13aZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList<InterfaceC20097813dd> arrayList2 = arrayList;
                    RunnableC20076113a8 runnableC20076113a8 = this;
                    Iterator<InterfaceC20097813dd> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        InterfaceC20097813dd next = it.next();
                        runnableC20076113a8.d.remove(next);
                        next.LIZIZ();
                    }
                }
            });
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (!this.d.isEmpty() && !this.e) {
            this.d.remove(0).LIZIZ();
            if (!this.b.booleanValue()) {
                this.a.post(this);
                return;
            }
        }
    }

    @Override // X.InterfaceC20087513by
    public final void LIZ(final AbstractC20074613Zt callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.b.booleanValue()) {
            this.d.add(callback);
            if (!this.e) {
                if (this.c) {
                    QmiHandler.postAtFrontOfQueue2(this.a, this);
                    return;
                } else {
                    this.a.post(this);
                    return;
                }
            }
            return;
        }
        if (this.e) {
            this.d.add(callback);
        } else {
            this.a.post(new Runnable() { // from class: X.13bn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    callback.LIZIZ();
                }
            });
        }
    }

    public RunnableC20076113a8(String sourceId, AnonymousClass0252 handler) {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = handler;
        int i = f;
        f = i + 1;
        boolean z3 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (C20051013Qr.LIZLLL.booleanValue()) {
            if (z && C20051013Qr.LIZ.booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = C20051013Qr.LIZ;
        }
        this.b = boolValueOf;
        if (C20051013Qr.LIZJ.booleanValue()) {
            if (!z || !C20051013Qr.LIZIZ) {
                z3 = false;
            }
        } else {
            z3 = C20051013Qr.LIZIZ;
        }
        this.c = z3;
        this.d = new CopyOnWriteArrayList<>();
    }
}
