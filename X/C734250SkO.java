package X;

import android.graphics.Typeface;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734250SkO {
    public static final C734270SkQ LIZ(TextStickerModel textStickerModel) {
        Intrinsics.checkNotNullParameter(textStickerModel, "<this>");
        C734270SkQ c734270SkQ = new C734270SkQ(null);
        List<String> textList = textStickerModel.getTextList();
        Intrinsics.checkNotNullParameter(textList, "<set-?>");
        c734270SkQ.LIZJ = textList;
        c734270SkQ.LIZLLL = textStickerModel.getTextMode();
        c734270SkQ.LJ = textStickerModel.getTextColor();
        c734270SkQ.LJFF = textStickerModel.getApplyShadow();
        c734270SkQ.LJI = textStickerModel.getAlignMode();
        Typeface typeface = textStickerModel.getTypeface();
        Intrinsics.checkNotNullParameter(typeface, "<set-?>");
        c734270SkQ.LJII = typeface;
        c734270SkQ.LJIIIIZZ = textStickerModel.getFontSize();
        c734270SkQ.LJIIIZ = textStickerModel.getStrokeWidth();
        c734270SkQ.LJIIJ = textStickerModel.getTextExtraList();
        c734270SkQ.LJIIJJI = textStickerModel.getAlpha();
        c734270SkQ.LJIIL = textStickerModel.getExtraLineSpacing();
        c734270SkQ.LJIILIIL = textStickerModel.getYOffset();
        c734270SkQ.LJIILJJIL = textStickerModel.isLeftAxis();
        c734270SkQ.LJIILL = textStickerModel.getMaxTBPadding();
        c734270SkQ.LJIILLIIL = textStickerModel.getTextLabelDrawableResId();
        c734270SkQ.LJIIZILJ = textStickerModel.getTextLabelHeightInPx();
        return c734270SkQ;
    }
}
