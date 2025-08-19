package X;

import java.util.Map;

/* renamed from: X.0sKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626800sKJ implements InterfaceC1606650rno {
    public final /* synthetic */ C1626780sKH LIZ;

    @Override // X.InterfaceC1606650rno
    public final /* synthetic */ void LIZIZ(Map map) {
    }

    @Override // X.InterfaceC1606650rno
    public final /* synthetic */ void onFirstFrame() {
    }

    @Override // X.InterfaceC1606650rno
    public final void onEnd() {
        InterfaceC1626810sKK interfaceC1626810sKK = this.LIZ.LJFF;
        if (interfaceC1626810sKK != null) {
            interfaceC1626810sKK.onEnd();
        }
    }

    @Override // X.InterfaceC1606650rno
    public final void onStart() {
        InterfaceC1626810sKK interfaceC1626810sKK = this.LIZ.LJFF;
        if (interfaceC1626810sKK != null) {
            interfaceC1626810sKK.onStart();
        }
    }

    @Override // X.InterfaceC1606650rno
    public final void onStop() {
        InterfaceC1626810sKK interfaceC1626810sKK = this.LIZ.LJFF;
        if (interfaceC1626810sKK != null) {
            interfaceC1626810sKK.onStop();
        }
    }

    public C1626800sKJ(C1626780sKH c1626780sKH) {
        this.LIZ = c1626780sKH;
    }

    @Override // X.InterfaceC1606650rno
    public final void LIZ(int i, int i2) {
        InterfaceC1626810sKK interfaceC1626810sKK = this.LIZ.LJFF;
        if (interfaceC1626810sKK != null) {
            interfaceC1626810sKK.LIZ(i, i2);
        }
    }

    @Override // X.InterfaceC1606650rno
    public final void LIZJ(float f, float f2, float f3, float f4) {
        InterfaceC1626810sKK interfaceC1626810sKK = this.LIZ.LJFF;
        if (interfaceC1626810sKK != null) {
            interfaceC1626810sKK.LIZIZ(f, f2, f3, f4);
        }
    }
}
