package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278791E1i implements InterfaceC2278951E1y {
    public final C2278761E1f LIZ;
    public final InterfaceC2278951E1y LIZIZ;

    @Override // X.InterfaceC2278951E1y
    public final C1E22 getCover() {
        return new C2278771E1g(this);
    }

    @Override // X.InterfaceC2278951E1y
    public final C1E23 getOpeningChatView() {
        return new C2278801E1j(this);
    }

    @Override // X.InterfaceC2278951E1y
    public final InterfaceC20091213cZ LIZ() {
        InterfaceC2278951E1y interfaceC2278951E1y = this.LIZIZ;
        if (interfaceC2278951E1y != null) {
            return interfaceC2278951E1y.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC2278951E1y
    public final void LIZIZ() {
        this.LIZ.LJ = true;
        InterfaceC2278951E1y interfaceC2278951E1y = this.LIZIZ;
        if (interfaceC2278951E1y != null) {
            interfaceC2278951E1y.LIZIZ();
        }
    }

    @Override // X.InterfaceC2278951E1y
    public final void LIZJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C2278761E1f c2278761E1f = this.LIZ;
        c2278761E1f.getClass();
        c2278761E1f.LJIIL = content;
        InterfaceC2278951E1y interfaceC2278951E1y = this.LIZIZ;
        if (interfaceC2278951E1y != null) {
            interfaceC2278951E1y.LIZJ(content);
        }
    }

    public C2278791E1i(C2278761E1f playState, InterfaceC2278951E1y interfaceC2278951E1y) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        this.LIZ = playState;
        this.LIZIZ = interfaceC2278951E1y;
    }

    @Override // X.InterfaceC2278951E1y
    public final void updateBackground(String str, int i) {
        C2278761E1f c2278761E1f = this.LIZ;
        c2278761E1f.LJIILIIL = str;
        c2278761E1f.LJIILJJIL = i;
        InterfaceC2278951E1y interfaceC2278951E1y = this.LIZIZ;
        if (interfaceC2278951E1y != null) {
            interfaceC2278951E1y.updateBackground(str, i);
        }
    }
}
