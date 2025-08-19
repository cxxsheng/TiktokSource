package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971150bGo implements InterfaceC971140bGn, InterfaceC971200bGt {
    public static final C971150bGo LIZIZ = new C971150bGo();
    public static final C971160bGp LIZJ;
    public final /* synthetic */ InterfaceC971140bGn LIZ = C971130bGm.LIZIZ;

    @Override // X.InterfaceC971200bGt
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC971200bGt
    public final void LIZJ() {
    }

    @Override // X.InterfaceC971200bGt
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC971140bGn
    public final void LJ(C971080bGh config, InterfaceC971240bGx interfaceC971240bGx) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.LJ(config, interfaceC971240bGx);
    }

    static {
        C971160bGp c971160bGp = new C971160bGp();
        LIZJ = c971160bGp;
        C971130bGm.LIZIZ.LIZ(c971160bGp);
    }

    @Override // X.InterfaceC971140bGn
    public final void LIZ(InterfaceC971200bGt callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C971160bGp c971160bGp = LIZJ;
        c971160bGp.getClass();
        c971160bGp.LIZ.add(callback);
    }
}
