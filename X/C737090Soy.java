package X;

import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Soy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737090Soy {
    public static final boolean LIZ(BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(baseSticker, "<this>");
        if ((!(baseSticker instanceof C733480Sj9) || C732820Si5.LJ((C733480Sj9) baseSticker)) && ((!(baseSticker instanceof TextStickerV2) || ((TextStickerV2) baseSticker).LLIILII().LIZIZ.isPlaceholder()) && !(baseSticker instanceof C733600SjL) && !(baseSticker instanceof HashTagSticker) && !(baseSticker instanceof C737040Sot) && !(baseSticker instanceof C734880SlP))) {
            if (baseSticker instanceof C737070Sow) {
                C737070Sow c737070Sow = (C737070Sow) baseSticker;
                if (c737070Sow.L != 2004 || c737070Sow.M.LIZIZ.LIZ.isCommentVideoNewType() || c737070Sow.M.LIZIZ.LIZ.isQuestionType() || C2268221DjV.LIZ().LIZLLL().enableCommentStickerNative()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
