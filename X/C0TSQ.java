package X;

import com.ss.android.ugc.aweme.experiment.SetThumbnailMinImageCntOne;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorThumbs;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.CreationModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSQ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSQ {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if ((CreationReviewerExtKt.LLLII(creationData) || ((!CreateEnableImageDynamic.LIZ() && !CreationReviewerExtKt.y(creationData)) || !CreateEnableImageDynamic.LIZ())) && !C767150TwM.LIZLLL(creationData) && !((Boolean) SetThumbnailMinImageCntOne.LIZ.getValue()).booleanValue() && !CreationReviewerExtKt.LLLIZZ(creationData)) {
            return 2;
        }
        return 1;
    }

    public static boolean LIZ(CreationData creationData) {
        boolean zAreEqual;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorThumbs thumbs;
        if (creationData == null) {
            return false;
        }
        CreationModel creationModel = creationData.getEditReportModel().getCreationModel();
        if (creationModel != null) {
            zAreEqual = Intrinsics.areEqual(creationModel.getDisableResourceAdd(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            return true;
        }
        if (creationData.getEditDuetModel().isImageDuet()) {
            CreationModel creationModel2 = creationData.getEditReportModel().getCreationModel();
            if (creationModel2 != null) {
                creationModel2.setDisableResourceAdd(Boolean.TRUE);
            }
            return true;
        }
        if (CreationReviewerExtKt.LLLIIL(creationData) || CreationReviewerExtKt.LLJILJILJ(creationData)) {
            return true;
        }
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig == null || (pageEditor = featureConfig.getPageEditor()) == null || (feature = pageEditor.getFeature()) == null || (thumbs = feature.getThumbs()) == null) {
            return false;
        }
        return thumbs.getDisableAddBtn();
    }

    public static boolean LIZJ(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        if (!CreateEnableImageDynamic.LIZ() && !C767150TwM.LIZLLL(creationData)) {
            return false;
        }
        if (!CreateEnableImageDynamic.LIZ() && !CreationReviewerExtKt.y(creationData)) {
            return false;
        }
        if ((!CreationReviewerExtKt.F0(creationData) && !CreationReviewerExtKt.LLLLLZ(creationData)) || CreationReviewerExtKt.LLIZLLLIL(creationData) || CreationReviewerExtKt.LLLFZ(creationData) || C0TWZ.LIZJ(creationData.getLivePhotoModel()) || CreationReviewerExtKt.LLJILJILJ(creationData)) {
            return false;
        }
        if ((CreationReviewerExtKt.LLIFFJFJJ(creationData) && !CreationReviewerExtKt.LLLLLZ(creationData)) || CreationReviewerExtKt.LLZLL(creationData)) {
            return false;
        }
        return true;
    }
}
