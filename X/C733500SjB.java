package X;

import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733500SjB implements C0SWV<C733410Sj2>, InterfaceC735350SmA {
    public final BaseSticker a;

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
            return this.a.LJJLIIIJ();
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

    public C733500SjB(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.a = sticker;
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        if (this.a.LJLI()) {
            return this.a.LJJLIIIIJ();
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
        BaseSticker baseSticker = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3137255f;
        }
        baseSticker.LLF(f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C733510SjC) {
            return Intrinsics.areEqual(this.a, ((C733510SjC) obj).a);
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
