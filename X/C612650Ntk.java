package X;

import Y.AObjectS152S0100000_14;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ntk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C612650Ntk<T> implements InterfaceC612660Ntl<T> {
    public final Function1<T, Unit> LIZ;
    public T LIZIZ;
    public final InterfaceC612660Ntl<T> LIZJ;

    public InterfaceC612660Ntl<T> LJFF() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC612660Ntl
    public final T getValue() {
        return LJFF().getValue();
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LJFF().LIZJ(owner);
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZLLL(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJFF().LIZLLL(observer);
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZ(T t2) {
        this.LIZIZ = t2;
        Function1<T, Unit> function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(t2);
        }
        LJFF().LIZ(t2);
    }

    @Override // X.InterfaceC612660Ntl
    public final void setValue(T t2) {
        this.LIZIZ = t2;
        Function1<T, Unit> function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(t2);
        }
        LJFF().setValue(t2);
    }

    public C612650Ntk(int i, boolean z) {
        InterfaceC612660Ntl<T> c982803m3;
        z = (i & 1) != 0 ? false : z;
        this.LIZ = null;
        if (!z) {
            c982803m3 = new C982703m2<>();
        } else {
            c982803m3 = new C982803m3<>();
        }
        this.LIZJ = c982803m3;
    }

    @Override // X.InterfaceC612660Ntl
    public final void LJ(LifecycleOwner owner, AObjectS152S0100000_14 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJFF().LJ(owner, observer);
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZIZ(LifecycleOwner owner, Observer<T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJFF().LIZIZ(owner, observer, z);
    }
}
