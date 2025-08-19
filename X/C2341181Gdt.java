package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341181Gdt implements InterfaceC2341101Gdl {
    public final InterfaceC2341211Gdw LIZ;
    public int LIZIZ;
    public AbstractC535460KsX LIZJ;
    public final boolean LIZLLL;

    @Override // X.InterfaceC2341101Gdl
    public final void stop() {
    }

    @Override // X.InterfaceC2341101Gdl
    public final AbstractC535460KsX LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2341101Gdl
    public final void start() {
        boolean z;
        int i = this.LIZIZ;
        if (i % 2 == 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = i + 1;
        if (z && this.LIZLLL) {
            this.LIZ.playAnimation();
        }
    }

    @Override // X.InterfaceC2341101Gdl
    public final void LIZIZ(C2341061Gdh c2341061Gdh) {
        this.LIZJ = c2341061Gdh;
    }

    public C2341181Gdt(C944460aZl target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        this.LIZLLL = true;
    }
}
