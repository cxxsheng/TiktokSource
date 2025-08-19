package X;

import androidx.lifecycle.Observer;

/* renamed from: X.1EAC, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EAC<D> implements Observer<D> {
    public final C1EAA<D> a;
    public final C1EAD<D> b;
    public boolean c;

    public final String toString() {
        return this.b.toString();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(D d) {
        this.b.LIZJ(this.a, d);
        this.c = true;
    }

    public C1EAC(C1EAA<D> c1eaa, C1EAD<D> c1ead) {
        this.a = c1eaa;
        this.b = c1ead;
    }
}
