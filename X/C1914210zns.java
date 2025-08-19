package X;

import android.os.SystemClock;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914210zns {
    public final C1914200znr LIZ;

    public final void LIZ() {
        C1914200znr c1914200znr = this.LIZ;
        synchronized (c1914200znr) {
            c1914200znr.LJ = true;
            c1914200znr.LJI = false;
            c1914200znr.LJII = false;
            QmiHandler.removeMessages2(c1914200znr.LJIIIIZZ, 1);
        }
    }

    public final void LIZIZ() {
        if (!this.LIZ.LIZJ() && !this.LIZ.LIZIZ()) {
            C1914200znr c1914200znr = this.LIZ;
            synchronized (c1914200znr) {
                if (c1914200znr.LJI) {
                    c1914200znr.LJII = true;
                    QmiHandler.removeMessages2(c1914200znr.LJIIIIZZ, 1);
                    c1914200znr.LIZLLL = c1914200znr.LIZJ - SystemClock.elapsedRealtime();
                }
            }
        }
    }

    public final void LIZJ() {
        boolean z;
        C1914200znr c1914200znr = this.LIZ;
        synchronized (c1914200znr) {
            z = c1914200znr.LJII;
        }
        if (z && !this.LIZ.LIZJ() && !this.LIZ.LIZIZ()) {
            this.LIZ.LIZLLL();
        }
    }

    public C1914210zns(final Function0 onTick) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        this.LIZ = new C1914200znr(Long.MAX_VALUE, 1000L, new InterfaceC1914220znt() { // from class: X.0znv
            @Override // X.InterfaceC1914220znt
            public final void onFinish() {
            }

            @Override // X.InterfaceC1914220znt
            public final void onStart() {
            }

            @Override // X.InterfaceC1914220znt
            public final void LIZ() {
                onTick.invoke();
            }
        });
    }
}
