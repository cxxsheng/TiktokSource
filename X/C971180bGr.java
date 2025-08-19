package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971180bGr implements InterfaceC971190bGs {
    public static final C971180bGr LIZIZ = new C971180bGr();
    public static final C971220bGv LIZJ;
    public final /* synthetic */ InterfaceC971190bGs LIZ = C971130bGm.LIZJ;

    @Override // X.InterfaceC971190bGs
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC971190bGs
    public final C971210bGu getCurrentUser() {
        return this.LIZ.getCurrentUser();
    }

    @Override // X.InterfaceC971190bGs
    public final boolean hasLogin() {
        return this.LIZ.hasLogin();
    }

    static {
        C971220bGv c971220bGv = new C971220bGv();
        LIZJ = c971220bGv;
        C971130bGm.LIZJ.LIZIZ(c971220bGv);
    }

    @Override // X.InterfaceC971190bGs
    public final void LIZIZ(C971220bGv callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C971220bGv c971220bGv = LIZJ;
        c971220bGv.getClass();
        c971220bGv.LIZ.add(callback);
    }
}
