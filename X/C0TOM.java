package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOM, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TOM {
    public static SmartVideoModel LIZ(AwemeDraft draft) {
        ArrayList<MediaModel> arrayList;
        HashMap<String, String> linkedHashMap;
        String strLLJIJIL;
        String strLLJILJILJ;
        ArrayList<SVMediaItem> arrayList2;
        int iLLILL;
        boolean zLLILIL;
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLLJJ = null;
        SmartVideoModel smartVideoModel = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI == null || (arrayList = c750150TNyLJJJJI.LLJILJIL()) == null) {
            arrayList = new ArrayList<>();
        }
        smartVideoModel.setSvSelectedMedia(arrayList);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        if (c750150TNyLJJJJI2 == null || (linkedHashMap = c750150TNyLJJJJI2.LLJI()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        smartVideoModel.setSvExtra(linkedHashMap);
        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
        if (c750150TNyLJJJJI3 != null) {
            strLLJIJIL = c750150TNyLJJJJI3.LLJIJIL();
        } else {
            strLLJIJIL = null;
        }
        smartVideoModel.setSvRecommendTemplateList(strLLJIJIL);
        C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
        if (c750150TNyLJJJJI4 != null) {
            strLLJILJILJ = c750150TNyLJJJJI4.LLJILJILJ();
        } else {
            strLLJILJILJ = null;
        }
        smartVideoModel.setSvSelectedTemplate(strLLJILJILJ);
        C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
        if (c750150TNyLJJJJI5 == null || (arrayList2 = c750150TNyLJJJJI5.LLJILLL()) == null) {
            arrayList2 = new ArrayList<>();
        }
        smartVideoModel.setSvSelectedTemplateMediaItemList(arrayList2);
        C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
        if (c750150TNyLJJJJI6 != null) {
            strLLJJ = c750150TNyLJJJJI6.LLJJ();
        }
        smartVideoModel.setSvSelectedTemplateTextItemList(strLLJJ);
        C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
        if (c750150TNyLJJJJI7 != null) {
            iLLILL = c750150TNyLJJJJI7.LLILL();
        } else {
            iLLILL = -1;
        }
        smartVideoModel.setSmartVideoType(iLLILL);
        C750150TNy c750150TNyLJJJJI8 = draft.LJJJJI();
        if (c750150TNyLJJJJI8 != null) {
            zLLILIL = c750150TNyLJJJJI8.LLILIL();
        } else {
            zLLILIL = false;
        }
        smartVideoModel.setSmartVideoMusicHasChanged(zLLILIL);
        return smartVideoModel;
    }
}
