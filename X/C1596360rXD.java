package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelEntranceDetail;
import com.bytedance.android.live.profit.privilege.model.touch.RichText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rXD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596360rXD {
    public static final IText LIZ(List<? extends RichText> list) {
        int iLongValue;
        int iLongValue2;
        IImageModel img;
        int i = 0;
        if (!(!list.isEmpty())) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ITextFormat iTextFormat = (ITextFormat) ((FlexModel) C21248617yr.LIZLLL(ITextFormat.class));
        ArrayList arrayList = new ArrayList();
        for (RichText richText : list) {
            int richTextType = richText.getRichTextType();
            if (richTextType == GiftPanelEntranceDetail.RichTextType.RichTextTypeText.getValue()) {
                String fontColor = richText.getFontColor();
                Intrinsics.checkNotNull(fontColor);
                iTextFormat.setColor(fontColor);
                Long fontSize = richText.getFontSize();
                if (fontSize != null && ((int) fontSize.longValue()) > 0) {
                    iLongValue = (int) fontSize.longValue();
                } else {
                    iLongValue = 13;
                }
                iTextFormat.setFontSize(iLongValue);
                Long weight = richText.getWeight();
                if (weight != null && ((int) weight.longValue()) > 0) {
                    iLongValue2 = (int) weight.longValue();
                } else {
                    iLongValue2 = LivePhotoEditExperiments.DEFAULT;
                }
                iTextFormat.setWeight(iLongValue2);
                sb.append(richText.getText());
            } else if (richTextType == GiftPanelEntranceDetail.RichTextType.RichTextTypeImg.getValue() && (img = richText.getImg()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('{');
                sb2.append(i);
                sb2.append(":image}");
                sb.append(StringBuilderCache.release(sb2));
                FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(ITextPiece.class);
                ITextPiece iTextPiece = (ITextPiece) flexModel;
                iTextPiece.setType(15);
                ITextPieceImage iTextPieceImage = (ITextPieceImage) ((FlexModel) C21248617yr.LIZLLL(ITextPieceImage.class));
                iTextPieceImage.setImageModel(img);
                iTextPiece.setImageValue(iTextPieceImage);
                arrayList.add(flexModel);
                i++;
            }
        }
        IText iText = (IText) ((FlexModel) C21248617yr.LIZLLL(IText.class));
        iText.setDefaultPattern(sb.toString());
        iText.setDefaultFormat(iTextFormat);
        iText.setPieces(arrayList);
        return iText;
    }
}
