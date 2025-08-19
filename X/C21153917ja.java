package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21153917ja implements C07VH, C17MZ {
    public final InterfaceC21154317je a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21153917ja(InterfaceC21154317je panelContextManager) {
        Intrinsics.checkNotNullParameter(panelContextManager, "panelContextManager");
        this.a = panelContextManager;
    }

    @Override // X.C17MZ
    public final void reportEvent(C21154217jd request) {
        C21143417ht session;
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.LIZIZ().length() > 0) {
            InterfaceC21157517kA interfaceC21157517kALJJIIZ = this.a.LJJIIZ();
            if (interfaceC21157517kALJJIIZ != null && (session = interfaceC21157517kALJJIIZ.getSession()) != null) {
                session.LIZIZ(new C21143517hu(request.LIZ(), request.LIZIZ(), new C21075617St(request.LIZJ())));
                return;
            } else {
                "no active recharge panel session".toString();
                throw new IllegalStateException("no active recharge panel session");
            }
        }
        "event_name cannot be empty".toString();
        throw new IllegalStateException("event_name cannot be empty");
    }
}
