package X;

import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733520SjD implements C0SWV<C733410Sj2>, InterfaceC735350SmA {
    public final C733600SjL a;

    @Override // X.InterfaceC735350SmA
    public final BaseSticker LIZ() {
        return this.a;
    }

    @Override // X.C0SWV
    public final InterfaceC726530SVc LJIIIIZZ() {
        return this.a.LLD();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // X.C0SWV
    public final int LJFF() {
        if (this.a.LJLI()) {
            return this.a.Z;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final int getStartTime() {
        if (this.a.LJLI()) {
            return this.a.LJJJLZIJ();
        }
        return 0;
    }

    public C733520SjD(C733600SjL sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.a = sticker;
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        if (this.a.LJLI()) {
            return this.a.H0;
        }
        return i;
    }

    @Override // X.C0SWV
    public final int LJII(int i) {
        if (this.a.LJLI()) {
            return this.a.LJJIIZI();
        }
        return i;
    }

    @Override // X.C0SX1
    public final void setAlpha(boolean z) {
        float f;
        C733600SjL c733600SjL = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3137255f;
        }
        c733600SjL.LLF(f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C733520SjD) {
            return Intrinsics.areEqual(this.a, ((C733520SjD) obj).a);
        }
        return false;
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        C733410Sj2 stickerData = (C733410Sj2) interfaceC726530SVc;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        this.a.LL(stickerData);
    }
}
