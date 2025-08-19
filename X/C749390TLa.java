package X;

import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.model.AVUploadSaveModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749390TLa {
    public static PublishModel LIZ(AwemeDraft draft) {
        String strLIZJ;
        String strLLJLIL;
        String strLJJLIIIJLLLLLLLZ;
        CoverPublishModel coverPublishModelLJJIFFI;
        UploadSaveModel uploadSaveModel;
        boolean zLJII;
        boolean zLLLII;
        UnModifyPublishParams unModifyPublishParamsLLJJJ;
        List<String> arrayList;
        List<String> arrayList2;
        List<String> listLJJLIIIJLJLI;
        List listFilterNotNull;
        List<String> listLJLIIIL;
        List listFilterNotNull2;
        AVUploadSaveModel aVUploadSaveModelLLJJJJ;
        ArrayList arrayListNewArrayList;
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLJFF = null;
        PublishModel publishModel = new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        C750060TNp c750060TNpLJIIZILJ = draft.LJIIZILJ();
        if (c750060TNpLJIIZILJ != null) {
            strLIZJ = c750060TNpLJIIZILJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        publishModel.setText(strLIZJ);
        publishModel.setCoverTsp(draft.LJJIIJZLJL());
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            strLLJLIL = c750150TNyLJJJJI.LLJLIL();
        } else {
            strLLJLIL = null;
        }
        publishModel.setCoverImagePath(strLLJLIL);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        if (c750150TNyLJJJJI2 != null) {
            strLJJLIIIJLLLLLLLZ = c750150TNyLJJJJI2.LJJLIIIJLLLLLLLZ();
        } else {
            strLJJLIIIJLLLLLLLZ = null;
        }
        publishModel.setHotSpotWord(strLJJLIIIJLLLLLLLZ);
        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
        if (c750150TNyLJJJJI3 != null) {
            coverPublishModelLJJIFFI = c750150TNyLJJJJI3.LJJIFFI();
        } else {
            coverPublishModelLJJIFFI = null;
        }
        publishModel.setCoverPublishModel(coverPublishModelLJJIFFI);
        C750060TNp c750060TNpLJIIZILJ2 = draft.LJIIZILJ();
        if (c750060TNpLJIIZILJ2 != null && c750060TNpLJIIZILJ2.LJ() != null) {
            List<AVTextExtraStruct> listLJ = draft.LJIIZILJ().LJ();
            if (listLJ == null) {
                arrayListNewArrayList = null;
            } else {
                arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(listLJ, new C1HDG()));
            }
            Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "transform(...)");
            publishModel.setTextExtra(arrayListNewArrayList);
        }
        C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
        if (c750150TNyLJJJJI4 != null && (aVUploadSaveModelLLJJJJ = c750150TNyLJJJJI4.LLJJJJ()) != null) {
            uploadSaveModel = new UploadSaveModel(false, false, null, null, 0, false, false, false, 0);
            uploadSaveModel.setWaterMark(aVUploadSaveModelLLJJJJ.isWaterMark());
            uploadSaveModel.setSaveLocal(aVUploadSaveModelLLJJJJ.isSaveLocal());
            uploadSaveModel.setLocalTempPath(aVUploadSaveModelLLJJJJ.getLocalTempPath());
            uploadSaveModel.setLocalFinalPath(aVUploadSaveModelLLJJJJ.getLocalFinalPath());
            uploadSaveModel.setSaveType(aVUploadSaveModelLLJJJJ.getSaveType());
            uploadSaveModel.setSaveToAlbum(aVUploadSaveModelLLJJJJ.getSaveToAlbum());
            uploadSaveModel.setSavePrivatePath(aVUploadSaveModelLLJJJJ.isSaveToAppPathInsteadOfAlbum());
            uploadSaveModel.setEnableSilentEnhancement(aVUploadSaveModelLLJJJJ.isEnableSilentEnhancement());
        } else {
            uploadSaveModel = null;
        }
        publishModel.setSaveModel(uploadSaveModel);
        C750060TNp c750060TNpLJIIZILJ3 = draft.LJIIZILJ();
        int iLJIILJJIL = 0;
        if (c750060TNpLJIIZILJ3 != null) {
            zLJII = c750060TNpLJIIZILJ3.LJII();
        } else {
            zLJII = false;
        }
        publishModel.setDisableDeleteTitleChain(zLJII);
        C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
        if (c750150TNyLJJJJI5 != null) {
            zLLLII = c750150TNyLJJJJI5.LLLII();
        } else {
            zLLLII = false;
        }
        publishModel.setFromShortCutPublish(zLLLII);
        C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
        if (c750150TNyLJJJJI6 != null) {
            iLJIILJJIL = c750150TNyLJJJJI6.LJIILJJIL();
        }
        publishModel.setCategoryDa(iLJIILJJIL);
        C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
        if (c750150TNyLJJJJI7 != null) {
            unModifyPublishParamsLLJJJ = c750150TNyLJJJJI7.LLJJJ();
        } else {
            unModifyPublishParamsLLJJJ = null;
        }
        publishModel.setUnmodifiablePublishParams(unModifyPublishParamsLLJJJ);
        C750060TNp c750060TNpLJIIZILJ4 = draft.LJIIZILJ();
        if (c750060TNpLJIIZILJ4 != null) {
            strLJFF = c750060TNpLJIIZILJ4.LJFF();
        }
        publishModel.setFixChain(strLJFF);
        C750150TNy c750150TNyLJJJJI8 = draft.LJJJJI();
        if (c750150TNyLJJJJI8 == null || (listLJLIIIL = c750150TNyLJJJJI8.LJLIIIL()) == null || (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(listLJLIIIL)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull2)) == null) {
            arrayList = new ArrayList<>();
        }
        publishModel.setMentionTextList(arrayList);
        C750150TNy c750150TNyLJJJJI9 = draft.LJJJJI();
        if (c750150TNyLJJJJI9 == null || (listLJJLIIIJLJLI = c750150TNyLJJJJI9.LJJLIIIJLJLI()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLJJLIIIJLJLI)) == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
            arrayList2 = new ArrayList<>();
        }
        publishModel.setHashtagTextList(arrayList2);
        return publishModel;
    }
}
