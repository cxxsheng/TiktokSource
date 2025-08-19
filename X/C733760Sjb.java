package X;

import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sjb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733760Sjb implements InterfaceC733730SjY<TextStickerV2> {
    public final /* synthetic */ TextStickerV2 a;

    @Override // X.InterfaceC733730SjY
    public final boolean LIZ(int i) {
        return false;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean L9() {
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.a.M;
        if (interfaceC733730SjY == null || !interfaceC733730SjY.L9()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final boolean LIZIZ() {
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = this.a.M;
        if (interfaceC733730SjY == null || !interfaceC733730SjY.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LIZLLL(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJFF(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJI(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJII(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIIZ(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJ(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILJJIL(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIILLIIL(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJ(TextStickerV2 textStickerV2) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJJLI(TextStickerV2 textStickerV2) {
    }

    public C733760Sjb(TextStickerV2 textStickerV2) {
        this.a = textStickerV2;
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILL(TextStickerV2 textStickerV2) {
        TextStickerV2 textStickerV22 = this.a;
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = textStickerV22.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIILL(textStickerV22);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIJ(TextStickerV2 textStickerV2) {
        TextStickerV2 textStickerV22 = this.a;
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = textStickerV22.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJ(textStickerV22);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJ(TextStickerV2 textStickerV2, BoundingBoxScene boundingBoxScene) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIIIZZ(TextStickerV2 textStickerV2, BoundingBoxScene boundingBoxScene) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIIL(TextStickerV2 textStickerV2, Float f) {
    }

    @Override // X.InterfaceC733730SjY
    public final /* bridge */ /* synthetic */ void LJIJI(TextStickerV2 textStickerV2, boolean z) {
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIIZILJ(BubbleItemType itemType, TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        TextStickerV2 textStickerV22 = this.a;
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = textStickerV22.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIZILJ(itemType, textStickerV22);
        }
    }

    @Override // X.InterfaceC733730SjY
    public final void LJIILIIL(BubbleItemType itemType, TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        TextStickerV2 textStickerV22 = this.a;
        textStickerV22.F = true;
        InterfaceC733730SjY<TextStickerV2> interfaceC733730SjY = textStickerV22.M;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIILIIL(itemType, textStickerV22);
        }
    }
}
