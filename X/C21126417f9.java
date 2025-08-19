package X;

import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21126417f9 implements C07VH {
    public static final String f = (String) C17WC.LJIIIZ.getValue(null, C17WC.LIZ[8]);
    public final InterfaceC1636450sZs a;
    public final InterfaceC21124817et b;
    public final CompositeDisposable c;
    public boolean d;
    public InterfaceC21125117ew e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
        this.e = null;
        this.d = false;
    }

    public C21126417f9(InterfaceC1636450sZs roomDataService, InterfaceC21124817et routerService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(routerService, "routerService");
        this.a = roomDataService;
        this.b = routerService;
        this.c = new CompositeDisposable();
    }
}
