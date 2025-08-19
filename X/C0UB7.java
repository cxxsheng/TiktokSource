package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchDefaultEffectMultiAssets;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchDefaultEffectSinglePhoto;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchDefaultEffectSingleVideo;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchGenericTemplateDataMultiAssets;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchGenericTemplateDataSinglePhoto;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchGenericTemplateDataSingleVideo;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateAddC3RecommendMultiAssets;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateAddC3RecommendSinglePhoto;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateAddC3RecommendSingleVideo;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateUseMultiAssetsConfig;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateUseSinglePhotoConfig;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateUseSingleVideoConfig;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageEffectUseAIRecommendConfig;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForMultiMaterials;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForSingleImage;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForSingleVideo;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipEnableFetchDefaultEffect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipEnableFetchGenericTemplateData;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateMultiAssetsNewExperiment;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateSinglePhotoNewExperiment;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateSingleVideoNewExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UB7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UB7 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (GenericTemplateSinglePhotoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleImage.LIZ(creationData)) {
            return ((Boolean) EditGenericTemplateAddC3RecommendSinglePhoto.LIZ.getValue()).booleanValue();
        }
        if (GenericTemplateSingleVideoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleVideo.LIZ(creationData)) {
            return ((Boolean) EditGenericTemplateAddC3RecommendSingleVideo.LIZ.getValue()).booleanValue();
        }
        if (GenericTemplateMultiAssetsNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForMultiMaterials.LIZ(creationData)) {
            return ((Boolean) EditGenericTemplateAddC3RecommendMultiAssets.LIZ.getValue()).booleanValue();
        }
        return false;
    }

    public static boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (GenericTemplateSinglePhotoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleImage.LIZ(creationData)) {
            return ((Boolean) EditFetchDefaultEffectSinglePhoto.LIZ.getValue()).booleanValue();
        }
        if (GenericTemplateSingleVideoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleVideo.LIZ(creationData)) {
            return ((Boolean) EditFetchDefaultEffectSingleVideo.LIZ.getValue()).booleanValue();
        }
        if (GenericTemplateMultiAssetsNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForMultiMaterials.LIZ(creationData)) {
            return ((Boolean) EditFetchDefaultEffectMultiAssets.LIZ.getValue()).booleanValue();
        }
        return ((Boolean) EditSlideSlipEnableFetchDefaultEffect.LIZ.getValue()).booleanValue();
    }

    public static boolean LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (GenericTemplateSinglePhotoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleImage.LIZ(creationData)) {
            return ((Boolean) EditFetchGenericTemplateDataSinglePhoto.LIZ.getValue()).booleanValue();
        }
        if (GenericTemplateSingleVideoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleVideo.LIZ(creationData)) {
            return ((Boolean) EditFetchGenericTemplateDataSingleVideo.LIZ.getValue()).booleanValue();
        }
        if (GenericTemplateMultiAssetsNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForMultiMaterials.LIZ(creationData)) {
            return ((Boolean) EditFetchGenericTemplateDataMultiAssets.LIZ.getValue()).booleanValue();
        }
        return ((Boolean) EditSlideSlipEnableFetchGenericTemplateData.LIZ.getValue()).booleanValue();
    }

    public static C0UAO LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (GenericTemplateSinglePhotoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleImage.LIZ(creationData)) {
            return (C0UAO) EditGenericTemplateUseSinglePhotoConfig.LIZIZ.getValue();
        }
        if (GenericTemplateSingleVideoNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForSingleVideo.LIZ(creationData)) {
            return (C0UAO) EditGenericTemplateUseSingleVideoConfig.LIZIZ.getValue();
        }
        if (GenericTemplateMultiAssetsNewExperiment.LIZ() && EditPageSupportSlipGenericTemplateForMultiMaterials.LIZ(creationData)) {
            return (C0UAO) EditGenericTemplateUseMultiAssetsConfig.LIZIZ.getValue();
        }
        return EditPageEffectUseAIRecommendConfig.LIZ();
    }
}
