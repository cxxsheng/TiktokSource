package X;

import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T25, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T25 {
    public static final String LIZ(TextStickerEditText textStickerEditText) {
        Intrinsics.checkNotNullParameter(textStickerEditText, "<this>");
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String fontType = textStickerEditText.getFontType();
        if (fontType == null) {
            fontType = "";
        }
        c0t36LJIIIIZZ.getClass();
        C1371380lgL c1371380lgLLJ = C0T36.LJ(fontType);
        if (c1371380lgLLJ != null) {
            return c1371380lgLLJ.LIZIZ;
        }
        return null;
    }
}
