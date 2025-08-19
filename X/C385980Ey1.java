package X;

import X.AbstractC386260EyT;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* renamed from: X.0Ey1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385980Ey1<T, V extends AbstractC386260EyT> implements C0EV9<T> {
    public T a;
    public T b;
    public final InterfaceC386270EyU<T, V> c;
    public final ParcelableSnapshotMutableState d;
    public InterfaceC386000Ey3<T> e;
    public C386170EyK<T, V> f;
    public boolean g;
    public boolean h;
    public long i;
    public final /* synthetic */ InfiniteTransition j;

    @Override // X.C0EV9
    public final T getValue() {
        return this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C385980Ey1(InfiniteTransition infiniteTransition, Object obj, Object obj2, C386560Eyx c386560Eyx, InterfaceC386000Ey3 interfaceC386000Ey3) {
        this.j = infiniteTransition;
        this.a = obj;
        this.b = obj2;
        this.c = c386560Eyx;
        C388910F6o.LJIILIIL();
        this.d = C388910F6o.LJ(obj, C385960Exz.LIZ);
        this.e = interfaceC386000Ey3;
        this.f = new C386170EyK<>(interfaceC386000Ey3, c386560Eyx, this.a, this.b);
    }
}
