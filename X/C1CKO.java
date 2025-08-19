package X;

import android.view.View;

/* renamed from: X.1CKO, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CKO implements InterfaceC2232881CKt {
    public boolean LIZ;
    public int LIZIZ;
    public final /* synthetic */ C1CKN LIZJ;

    @Override // X.InterfaceC2232881CKt
    public final void onAnimationStart() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.LIZ = false;
    }

    @Override // X.InterfaceC2232881CKt
    public final void LIZIZ(View view) {
        this.LIZ = true;
    }

    public C1CKO(C1CKN c1ckn) {
        this.LIZJ = c1ckn;
    }

    @Override // X.InterfaceC2232881CKt
    public final void LIZ(View view) {
        if (this.LIZ) {
            return;
        }
        C1CKN c1ckn = this.LIZJ;
        c1ckn.f = null;
        super/*android.view.ViewGroup*/.setVisibility(this.LIZIZ);
    }
}
