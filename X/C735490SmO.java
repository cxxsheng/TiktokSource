package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735490SmO implements C0SE1<TextStickerV2> {
    public final TextStickerV2 LIZ;

    public C735490SmO(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = sticker;
    }

    @Override // X.C0SE1
    public final StickerItemModel LIZJ(int i) {
        return C733560SjH.LIZLLL(this.LIZ, i, "");
    }

    @Override // X.C0SE1
    public final StickerItemModel LIZ(int i, StickerContainer stickerContainer) {
        return C733560SjH.LIZLLL(this.LIZ, i, String.valueOf(System.currentTimeMillis()));
    }

    @Override // X.C0SE1
    public final StickerItemModel LIZIZ(int i, int i2, int i3, String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strLLIIL = this.LIZ.LLIIL(i, i2, i3, dir);
        if (strLLIIL == null) {
            return null;
        }
        return C733560SjH.LIZLLL(this.LIZ, i, strLLIIL);
    }
}
