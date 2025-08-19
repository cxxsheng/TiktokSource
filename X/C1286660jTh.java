package X;

import com.bytedance.apm6.foundation.context.ApmContext;

/* renamed from: X.0jTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286660jTh implements InterfaceC1287070jUM {
    public volatile boolean a;
    public final InterfaceC1287070jUM b;

    public C1286660jTh() {
        if (ApmContext.LJIIIIZZ()) {
            this.b = new C1286670jTi();
        } else {
            this.b = new C1286760jTr();
        }
    }

    @Override // X.InterfaceC1287070jUM
    public final synchronized void LIZIZ(C1286900jU5 c1286900jU5) {
        this.b.LIZIZ(c1286900jU5);
    }

    @Override // X.InterfaceC1287070jUM
    public final synchronized void LJII(String str) {
        this.b.LJII(str);
    }

    @Override // X.InterfaceC1287070jUM
    public final void LIZ(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        this.b.LIZ(z, z2);
    }

    @Override // X.InterfaceC1287070jUM
    public final synchronized void LJIILL(String str, boolean z) {
        this.b.LJIILL(str, z);
    }
}
