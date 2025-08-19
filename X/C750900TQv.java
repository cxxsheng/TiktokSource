package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.ugc.aweme.common.LocationInfoEntry;
import com.ss.ugc.aweme.common.StyleInfoEntry;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.TextModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750900TQv {
    public static CaptionModel LIZ(AwemeDraft draft) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(draft, "draft");
        InfoStickerModel infoStickerModelLJJLIIIJ = draft.LJJLIIIJ();
        float fLIZIZ = C750920TQx.LIZIZ(draft);
        if (infoStickerModelLJJLIIIJ == null || (list = infoStickerModelLJJLIIIJ.stickers) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            StickerItemModel stickerItemModel = (StickerItemModel) obj;
            if (stickerItemModel.type == 5 && Intrinsics.areEqual(stickerItemModel.extra, "subtitle")) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        StickerItemModel stickerItemModel2 = (StickerItemModel) arrayList.get(0);
        StyleInfoEntry styleInfoEntry = new StyleInfoEntry(0L, 0L, null, 28, 0, 1);
        styleInfoEntry.setFontId(infoStickerModelLJJLIIIJ.mFontId);
        styleInfoEntry.setTextColor(infoStickerModelLJJLIIIJ.mColor);
        styleInfoEntry.setTextBorderColor(C734370Ska.LIZ(infoStickerModelLJJLIIIJ.mColor));
        styleInfoEntry.setBgStyle(C754900Tcb.LIZJ(infoStickerModelLJJLIIIJ.mBgMode));
        styleInfoEntry.setAlignType(C754900Tcb.LIZ(infoStickerModelLJJLIIIJ.mAlign));
        LocationInfoEntry locationInfoEntry = new LocationInfoEntry(0.0d, 1.0d, 0.0d, 0.0d, false, 0.0d, false, -1.0f);
        locationInfoEntry.setTransformx(C751110TRq.LIZJ(stickerItemModel2.currentOffsetX, false));
        locationInfoEntry.setTransformy(C751110TRq.LIZJ(stickerItemModel2.currentOffsetY, true));
        locationInfoEntry.setRotation(-stickerItemModel2.rotateAngle);
        locationInfoEntry.setScale(stickerItemModel2.scale);
        locationInfoEntry.setCanvasRatio(fLIZIZ);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel3 = (StickerItemModel) it.next();
            TextModel textModel = new TextModel("", 0, 0, 0, new ArrayList());
            textModel.setStartTime(stickerItemModel3.startTime);
            textModel.setEndTime(stickerItemModel3.endTime);
            String path = stickerItemModel3.path;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            textModel.setText(path);
            textModel.setLayer(stickerItemModel3.layerWeight);
            arrayList2.add(textModel);
        }
        return new CaptionModel(null, styleInfoEntry, locationInfoEntry, arrayList2, null, null, null);
    }
}
