package X;

import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVU extends C0STR {
    public C0SVU() {
        super("has_read_text_audio");
    }

    @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
    public final String LIZIZ(TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
        return String.valueOf(textStickerV2.LLIILII().LIZIZ.getHasReadTextAudio());
    }

    @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
    public final void LIZ(TextStickerV2 textStickerV2, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
        TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
        if (str != null) {
            z = Boolean.parseBoolean(str);
        } else {
            z = false;
        }
        textStickerModel.setHasReadTextAudio(z);
    }
}
