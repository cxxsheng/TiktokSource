package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17HG, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HG implements C17GK {
    public final WeakReference<C17GK> a;

    public C17HG(C17GK handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = new WeakReference<>(handler);
    }

    @Override // X.C17GK
    public final void LJIIJ(C14SL<?, ? extends Exception> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C17GK c17gk = this.a.get();
        if (c17gk != null) {
            c17gk.LJIIJ(result);
        }
    }
}
