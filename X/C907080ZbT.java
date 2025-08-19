package X;

import androidx.lifecycle.Observer;

/* renamed from: X.0ZbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C907080ZbT<T> implements Observer<T> {
    public final int a;
    public final Observer<? super T> b;
    public final boolean c;
    public final /* synthetic */ C907040ZbP d;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        if (!this.c && this.a >= this.d.a) {
            return;
        }
        this.b.onChanged(t2);
    }

    public C907080ZbT(C907040ZbP c907040ZbP, int i, Observer<? super T> observer, boolean z) {
        this.d = c907040ZbP;
        this.a = i;
        this.b = observer;
        this.c = z;
    }
}
