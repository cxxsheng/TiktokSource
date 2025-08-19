package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525110Kbq implements InterfaceC525100Kbp {
    public final WeakReference<InterfaceC525100Kbp> a;

    @Override // X.InterfaceC525100Kbp
    public final void LIZLLL() {
        InterfaceC525100Kbp interfaceC525100Kbp = this.a.get();
        if (interfaceC525100Kbp != null) {
            interfaceC525100Kbp.LIZLLL();
        }
    }

    @Override // X.InterfaceC525100Kbp
    public final void onComplete() {
        InterfaceC525100Kbp interfaceC525100Kbp = this.a.get();
        if (interfaceC525100Kbp != null) {
            interfaceC525100Kbp.onComplete();
        }
    }

    public C525110Kbq(InterfaceC525100Kbp delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = new WeakReference<>(delegate);
    }

    @Override // X.InterfaceC525100Kbp
    public final void LIZIZ(double d) {
        InterfaceC525100Kbp interfaceC525100Kbp = this.a.get();
        if (interfaceC525100Kbp != null) {
            interfaceC525100Kbp.LIZIZ(d);
        }
    }
}
