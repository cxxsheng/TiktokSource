package X;

import androidx.compose.runtime.AtomicInt;

/* renamed from: X.0FRC, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FRC implements C0FRD {
    public final AtomicInt a = new AtomicInt(0);

    @Override // X.C0FRD
    public /* synthetic */ C0FR2 LJIILJJIL(C0FR2 c0fr2, C0FR2 c0fr22, C0FR2 c0fr23) {
        return null;
    }

    public final boolean LJIILL(int i) {
        if ((i & this.a.get()) != 0) {
            return true;
        }
        return false;
    }

    public final void LJIIZILJ(int i) {
        int i2;
        do {
            i2 = this.a.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!this.a.compareAndSet(i2, i2 | i));
    }
}
