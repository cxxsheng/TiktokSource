package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModelKt;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417960GKh {
    public static final /* synthetic */ int LIZ = 0;

    public static AICreationModel LIZ(EditPageSlideEffectMobModel model, AICreationRetryContext retryContext) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(retryContext, "retryContext");
        AICreationModel aICreationModelLIZ = AICreationModelKt.LIZ(model);
        aICreationModelLIZ.setLoraRetryContext(retryContext);
        String aiType = aICreationModelLIZ.getAiType();
        if (aiType == null || aiType.length() == 0) {
            AICreationEditModel aiCreationEditModel = model.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                numValueOf = Integer.valueOf(aiCreationEditModel.getAigcType());
            } else {
                numValueOf = null;
            }
            return aICreationModelLIZ.copy(aICreationModelLIZ.isAICreationProp, aICreationModelLIZ.effect, aICreationModelLIZ.effectList, aICreationModelLIZ.keyword, aICreationModelLIZ.effectString, aICreationModelLIZ.aigcCreateWay, aICreationModelLIZ.fromPropId, aICreationModelLIZ.aiCreationEnterFrom, aICreationModelLIZ.presetMusic, aICreationModelLIZ.suiteEffectId, aICreationModelLIZ.aigcMobData, C418540GMn.LJJL(numValueOf), aICreationModelLIZ.rawMediaList, aICreationModelLIZ.coverPath, aICreationModelLIZ.extra, aICreationModelLIZ.aigcFromGroupId, aICreationModelLIZ.fromScenario, aICreationModelLIZ.ugcLoraData, aICreationModelLIZ.aiEntrance, aICreationModelLIZ.loraModel, aICreationModelLIZ.multiPortraitModel, aICreationModelLIZ.aigcRecordParams, aICreationModelLIZ.loraPortraitPic, aICreationModelLIZ.aiCreationQueueInfo, aICreationModelLIZ.newPipelineData, aICreationModelLIZ.aigcInputResource, aICreationModelLIZ.forceDurationMS, aICreationModelLIZ.referenceImageInfoString, aICreationModelLIZ.initInsertTopMusic, aICreationModelLIZ.modelIdList, aICreationModelLIZ.backupEffect, aICreationModelLIZ.aigcGeneratedMode, aICreationModelLIZ.publishModelId, aICreationModelLIZ.publishModelPicPath, aICreationModelLIZ.infiniAvatarList, aICreationModelLIZ.aigcGenerateResourceType, aICreationModelLIZ.retryScene, aICreationModelLIZ.loraRetryContext, aICreationModelLIZ.aigcGenerateLivePhotoList, aICreationModelLIZ.unifyLoadingCover, aICreationModelLIZ.fusionToolsData);
        }
        return aICreationModelLIZ;
    }
}
