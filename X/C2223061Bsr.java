package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223061Bsr implements InterfaceC2223161Bt1 {
    public final C1096570eX6 LIZ;
    public final float LIZIZ;

    @Override // X.InterfaceC2223161Bt1
    public final void GetDescent() {
    }

    @Override // X.InterfaceC2223161Bt1
    public final void Hide() {
    }

    @Override // X.InterfaceC2223161Bt1
    public final float GetAdvance() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2223161Bt1
    public final float GetAscent() {
        return -this.LIZ.LIZJ;
    }

    public C2223061Bsr(C1096570eX6 attachment, float f) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        this.LIZ = attachment;
        this.LIZIZ = f;
    }
}
