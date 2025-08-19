package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C864510Xp0<S, T> implements InterfaceC864550Xp4<S, T> {
    public final InterfaceC864560Xp5<S, T> LIZ;
    public T LIZIZ;
    public S LIZJ;

    public void LIZLLL(S s, T t2) {
    }

    @Override // X.InterfaceC864550Xp4
    public final S LIZIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C864510Xp0(InterfaceC864560Xp5<S, ? extends T> interfaceC864560Xp5) {
        this.LIZ = interfaceC864560Xp5;
    }

    @Override // X.InterfaceC864550Xp4
    public final T LIZ(S s) {
        T tLIZ;
        T t2;
        if (LIZJ(this.LIZJ, s) && (t2 = this.LIZIZ) != null) {
            this.LIZJ = s;
            return t2;
        }
        this.LIZJ = s;
        InterfaceC864560Xp5<S, T> interfaceC864560Xp5 = this.LIZ;
        if (interfaceC864560Xp5 != null) {
            tLIZ = interfaceC864560Xp5.LIZ(s);
        } else {
            tLIZ = null;
        }
        this.LIZIZ = tLIZ;
        LIZLLL(s, tLIZ);
        return this.LIZIZ;
    }

    public boolean LIZJ(S s, S s2) {
        return Intrinsics.areEqual(s, s2);
    }
}
