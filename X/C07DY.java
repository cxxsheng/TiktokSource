package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07DY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07DY implements InterfaceC1825806yj {
    public final ElementType LIZ;
    public final C1806206vZ LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C07D8 LJ;

    @Override // X.InterfaceC1825806yj
    public final void LIZJ() {
        this.LIZLLL = true;
    }

    @Override // X.InterfaceC1825806yj
    public final void LJFF() {
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1825806yj
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1825806yj
    public final C07D8 LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1825806yj
    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1825806yj
    public final ElementType LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1825806yj
    public final C1806206vZ getButton() {
        return this.LIZIZ;
    }

    public C07DY(ElementType ofElement, C1806206vZ button) {
        Intrinsics.checkNotNullParameter(ofElement, "ofElement");
        Intrinsics.checkNotNullParameter(button, "button");
        this.LIZ = ofElement;
        this.LIZIZ = button;
    }
}
