package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0znq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914190znq {
    public final long LIZ;
    public final C1914200znr LIZIZ;

    public final boolean LIZIZ() {
        boolean z;
        C1914200znr c1914200znr = this.LIZIZ;
        synchronized (c1914200znr) {
            z = c1914200znr.LJI;
        }
        return z;
    }

    public final void LIZ() {
        C1914200znr c1914200znr = this.LIZIZ;
        synchronized (c1914200znr) {
            c1914200znr.LJ = true;
            c1914200znr.LJI = false;
            c1914200znr.LJII = false;
            QmiHandler.removeMessages2(c1914200znr.LJIIIIZZ, 1);
        }
    }

    public C1914190znq(long j, final Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.LIZ = j;
        this.LIZIZ = new C1914200znr(this.LIZ, this.LIZ, new InterfaceC1914220znt() { // from class: X.0znu
            @Override // X.InterfaceC1914220znt
            public final void LIZ() {
            }

            @Override // X.InterfaceC1914220znt
            public final void onStart() {
            }

            @Override // X.InterfaceC1914220znt
            public final void onFinish() {
                onFinish.invoke();
            }
        });
    }
}
