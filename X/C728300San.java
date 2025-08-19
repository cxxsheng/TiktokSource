package X;

import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0San, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728300San implements InterfaceC734820SlJ {
    public final InterfaceC733950Sju a;

    @Override // X.InterfaceC734820SlJ
    public final boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJFF(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIIZZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIZILJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIJJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIILJJIL(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public C728300San(InterfaceC733950Sju stickerService) {
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        this.a = stickerService;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.a.LJII();
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIL(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LJIJ(BaseSticker baseSticker, int i, float f, float f2, float f3, float f4, float f5) {
        C734830SlK.LIZ(this, baseSticker, i, f, f2, f3, f4);
        return null;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LIZLLL(BaseSticker baseSticker, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        C734830SlK.LIZIZ(this, baseSticker, f, f2, f3, f4, f5, f6);
        return null;
    }
}
