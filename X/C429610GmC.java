package X;

import android.view.KeyEvent;

/* renamed from: X.0GmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429610GmC implements InterfaceC429700GmL {
    public final /* synthetic */ C0GR3 a;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public C429610GmC(C0GR3 c0gr3) {
        this.a = c0gr3;
    }

    @Override // X.InterfaceC429700GmL
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.a.onKeyDown(i, keyEvent);
    }
}
