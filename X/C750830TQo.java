package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.ugc.aweme.common.LocationInfoEntry;
import com.ss.ugc.aweme.creative.TextModel;

/* renamed from: X.0TQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750830TQo {
    public static final StickerItemModel LIZ(TextModel textModel, LocationInfoEntry locationInfoEntry, boolean z) {
        String text;
        String str;
        if (z) {
            text = "";
        } else {
            text = textModel.getText();
        }
        if (z) {
            str = "subtitle_rule";
        } else {
            str = "subtitle";
        }
        StickerItemModel stickerItemModel = new StickerItemModel("", text, str, textModel.getLayer(), false, textModel.getStartTime(), textModel.getEndTime(), 5);
        stickerItemModel.currentOffsetX = C751110TRq.LIZIZ((float) locationInfoEntry.getTransformx(), false);
        stickerItemModel.currentOffsetY = C751110TRq.LIZIZ((float) locationInfoEntry.getTransformy(), true);
        stickerItemModel.rotateAngle = -((float) locationInfoEntry.getRotation());
        float scale = (float) locationInfoEntry.getScale();
        stickerItemModel.scale = scale;
        stickerItemModel.stickerDrawScale = scale;
        stickerItemModel.initWidth = C734050Sk4.LIZIZ(textModel.getText());
        stickerItemModel.initHeight = C734050Sk4.LIZ(r1, textModel.getText());
        return stickerItemModel;
    }
}
