package X;

import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0STT, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STT extends C0STR {
    public C0STT() {
        super("audio_track_duration");
    }

    @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
    public final String LIZIZ(TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
        return String.valueOf(textStickerV2.LLIILII().LIZIZ.getAudioTrackDuration());
    }

    @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
    public final void LIZ(TextStickerV2 textStickerV2, String str) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
        TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        textStickerModel.setAudioTrackDuration(iIntValue);
    }
}
