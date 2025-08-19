package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.setting.AIBugfixSavePathLost;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS1S4000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS5S1500000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0GJB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJB {
    public final CreationData LIZ;
    public final DraftLoadFrom LIZIZ;
    public final InfiniProjectData LIZJ;
    public final AigcLivePhotoInfo LIZLLL;
    public final EditPageSlideEffectMobModel LJ;
    public final AICreationEditModel LJFF;
    public final AICreationQueueInfo LJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v80, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v28, types: [T, java.lang.String] */
    public final boolean LIZLLL(Context context, AwemeDraft draft) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        String strLJJL;
        List listListOf;
        String effectId;
        AIGCUGCLORAData ugcLoraData;
        AIGCNewPipelineData newPipelineData;
        AIGCUGCLORAData ugcLoraData2;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String draftDirFilePath;
        String effectListString;
        InfiniPackData infiniPackData2;
        String nleString;
        String effectListString2;
        String effectId2;
        InfiniPackData infiniPackData3;
        String nleString2;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        CreationData creationDataLIZJ;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo2;
        Effect effect;
        String nleString3;
        InfiniPackData infiniPackData4;
        String nleString4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        AICreationQueueInfo aICreationQueueInfo = this.LJI;
        if ((aICreationQueueInfo != null ? aICreationQueueInfo.getAsyncGeneratedResult() : null) != null) {
            C417920GKd.LIZJ("processJumpWhenComplete by multiMode");
            AICreationQueueInfo aICreationQueueInfo2 = this.LJI;
            if (aICreationQueueInfo2 == null || !(C0GO5.LJFF(this.LIZLLL, Integer.valueOf(aICreationQueueInfo2.getStatus())) == 3 || (C0GO5.LJFF(this.LIZLLL, Integer.valueOf(this.LJI.getStatus())) == 4 && ((infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ.getPackData())) == null || (nleString4 = infiniPackData4.getNleString()) == null || nleString4.length() == 0)))) {
                return false;
            }
            Activity activityLIZ = LIZ(context);
            String strLIZIZ = draft.LIZIZ();
            C2268221DjV.LIZ().LJJLIIIJL();
            AwemeDraft awemeDraftQueryDraft = C0GGK.LIZJ.queryDraft(strLIZIZ, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(560)));
            if (awemeDraftQueryDraft == null || (orNull = IExternalService.Companion.getOrNull()) == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null || (creationDataLIZJ = CreationDataDraftExtKt.LIZJ(awemeDraftQueryDraft, "ai_dance_update", null, null)) == null) {
                return false;
            }
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraftQueryDraft.LJJLIIIIJ();
            Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
            InfiniProjectData infiniProjectData2 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ;
            InfiniPackData infiniPackData5 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData2.getPackData());
            if (infiniPackData5 == null || (editPageEffectData2 = infiniPackData5.getEditPageEffectData()) == null || (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel()) == null || (aiCreationQueueInfo2 = aiCreationEditModel2.getAiCreationQueueInfo()) == null) {
                return false;
            }
            if (C0GO5.LJFF(this.LIZLLL, Integer.valueOf(aiCreationQueueInfo2.getStatus())) != 3) {
                if (C0GO5.LJFF(this.LIZLLL, Integer.valueOf(aiCreationQueueInfo2.getStatus())) != 4) {
                    return false;
                }
                InfiniPackData infiniPackData6 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData2.getPackData());
                if (infiniPackData6 != null && (nleString3 = infiniPackData6.getNleString()) != null && nleString3.length() != 0) {
                    return false;
                }
            }
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            boolean z = UnifyAIGCEffectConfig.LJII(creationDataLIZJ) == AIGCRenderStrategy.CLIENT_RENDER;
            if (UnifyAIGCEffectConfig.LJI(creationDataLIZJ) || (z && ((effect = editPageSlideEffectMobModel2.getEffect()) == null || !C418540GMn.LJJJJLI(effect)))) {
                iAICreationQueueServiceAiCreationQueueService.changeToClientRenderAIGCDraftAndOpen(activityLIZ, strLIZIZ, "click_draft_entrance");
                return true;
            }
            iAICreationQueueServiceAiCreationQueueService.restoreEffectEnvAndOpenAIGCDraft(LIZ(activityLIZ), strLIZIZ, z);
            return true;
        }
        C417920GKd.LIZJ("processJumpWhenComplete by legal");
        AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL = C2268221DjV.LIZ().LJJLIL();
        AICreationQueueInfo aICreationQueueInfo3 = this.LJI;
        AICreationTaskInfo aICreationTaskInfo = aICreationQueueServiceImplLJJLIL.getAICreationTaskInfo(aICreationQueueInfo3 != null ? aICreationQueueInfo3.getTaskId() : null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkResourceValidity, useQueue: ");
        AICreationQueueInfo aICreationQueueInfo4 = this.LJI;
        sb.append(aICreationQueueInfo4 != null ? Boolean.valueOf(aICreationQueueInfo4.getUseQueue()) : null);
        sb.append(", status: ");
        AICreationQueueInfo aICreationQueueInfo5 = this.LJI;
        sb.append(aICreationQueueInfo5 != null ? Integer.valueOf(aICreationQueueInfo5.getStatus()) : null);
        LIZJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("ai_draft_load_error", new ALambdaS482S0200000_9(this.LJI, aICreationTaskInfo, 254));
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ2 = draft.LJJLIIIIJ();
        Intrinsics.checkNotNull(infiniProjectDraftDataLJJLIIIIJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData");
        InfiniProjectData infiniProjectData3 = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ2;
        InfiniPackData infiniPackData7 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData3.getPackData());
        if (infiniPackData7 == null || (editPageEffectData = infiniPackData7.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null) {
            return false;
        }
        if (aiCreationQueueInfo.getStatus() == 4 && (infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData3.getPackData())) != null && (nleString2 = infiniPackData3.getNleString()) != null && nleString2.length() != 0) {
            return false;
        }
        aiCreationQueueInfo.setStatus(3);
        C2268221DjV.LIZ().LJJLIL().updateTaskInfoStatus(CollectionsKt__CollectionsKt.arrayListOf(new AICreationTaskInfo(null, null, aiCreationQueueInfo.getTaskId(), 3, null, 0, null, null, 0L, null, null, null, null, null, null, 0, 0, false, 16777203)));
        String aigcGeneratedMode = aiCreationEditModel.getAigcGeneratedMode();
        Effect effect2 = editPageSlideEffectMobModel.getEffect();
        if (effect2 == null || (strLJJL = C418540GMn.LJIIJ(effect2)) == null) {
            strLJJL = C418540GMn.LJJL(aICreationTaskInfo != null ? Integer.valueOf(aICreationTaskInfo.getAigcType()) : null);
            if (strLJJL == null) {
                strLJJL = "lora_ai_ugc";
            }
        }
        Effect effect3 = editPageSlideEffectMobModel.getEffect();
        if (effect3 == null || (effectId2 = effect3.getEffectId()) == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(effectId2)) == null) {
            listListOf = (aICreationTaskInfo == null || (effectId = aICreationTaskInfo.getEffectId()) == null) ? null : CollectionsKt__CollectionsJVMKt.listOf(effectId);
        }
        CreativeMonitorExperiment.LJII("enter_aigc_created_edit_page", new ALambdaS1S4000000_9(aigcGeneratedMode, strLJJL, String.valueOf(listListOf), "draft_box", 8));
        String savePath = aiCreationQueueInfo.getSavePath();
        String str = "";
        if (AIBugfixSavePathLost.INSTANCE.getEnable() && savePath.length() == 0) {
            String creationId = this.LIZ.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            Effect effect4 = editPageSlideEffectMobModel.getEffect();
            if ((effect4 == null || (effectListString2 = effect4.getEffectId()) == null) && (effectListString2 = editPageSlideEffectMobModel.getEffectListString()) == null) {
                effectListString2 = "";
            }
            savePath = C0GHL.LIZ(creationId, effectListString2);
            aiCreationQueueInfo.setSavePath(savePath);
        }
        LIZJ("checkResourceValidity, draftId: " + draft.LJJIJIIJI() + ", taskId: " + aiCreationQueueInfo.getTaskId() + ", mediaType: " + aiCreationQueueInfo.getMediaType() + ", savePath: " + savePath + ", taskInfo: " + aICreationTaskInfo);
        if (aiCreationQueueInfo.getMediaType() == AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto.getValue()) {
            StringBuilder sb2 = new StringBuilder("checkResourceValidity, livePhotoInfo: ");
            sb2.append(aiCreationEditModel.getAigcGenerateLivePhotoList());
            sb2.append(", cover: ");
            sb2.append(aICreationTaskInfo != null ? aICreationTaskInfo.getCoverPath() : null);
            LIZJ(sb2.toString());
            List<AIGenerationLivePhotoInfo> aigcGenerateLivePhotoList = aiCreationEditModel.getAigcGenerateLivePhotoList();
            if (aigcGenerateLivePhotoList == null) {
                C1212670hYM.LIZIZ("");
                return false;
            }
            String strLIZIZ2 = LIZIZ(savePath);
            editPageSlideEffectMobModel.setAICreationProp(false);
            AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL2 = C2268221DjV.LIZ().LJJLIL();
            Activity activityLIZ2 = LIZ(context);
            String strLJJIJIIJI = draft.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
            aICreationQueueServiceImplLJJLIL2.changeToNormalLivePhotoDraftAndOpen(activityLIZ2, strLJJIJIIJI, aigcGenerateLivePhotoList, strLIZIZ2, "click_draft_entrance", aiCreationEditModel3 != null ? aiCreationEditModel3.getPublishModelId() : null);
            return true;
        }
        if (aiCreationQueueInfo.getMediaType() == AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo.getValue()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = savePath + "video_0.mp4";
            String strLIZIZ3 = LIZIZ(savePath);
            if (!FileUtils.LIZ((String) objectRef.element)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(savePath);
                sb3.append("aiDance.mp4");
                objectRef.element = StringBuilderCache.release(sb3);
            }
            C0GGY c0ggy = C0GGY.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("videoPath = ");
            sb4.append((String) objectRef.element);
            sb4.append("， isExist = ");
            sb4.append(FileUtils.LIZ((String) objectRef.element));
            C1G59.LJII(c0ggy, "AICreationEffectRestoreHandler", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("taskId:");
            sb5.append(aiCreationQueueInfo.getTaskId());
            sb5.append(", effectId:");
            Effect effect5 = editPageSlideEffectMobModel.getEffect();
            if (effect5 == null || (effectListString = effect5.getEffectId()) == null) {
                effectListString = editPageSlideEffectMobModel.getEffectListString();
            }
            sb5.append(effectListString);
            sb5.append(", nle:");
            InfiniPackData infiniPackData8 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData3.getPackData());
            sb5.append(infiniPackData8 != null ? infiniPackData8.getNleString() : null);
            C1G59.LJII(c0ggy, "AICreationEffectRestoreHandler", StringBuilderCache.release(sb5));
            if (!FileUtils.LIZ((String) objectRef.element) || (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData3.getPackData())) == null || (nleString = infiniPackData2.getNleString()) == null || nleString.length() == 0) {
                CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS5S1500000_9(draft, (AwemeDraft) objectRef, (Ref.ObjectRef<String>) strLIZIZ3, (String) editPageSlideEffectMobModel, (EditPageSlideEffectMobModel) aICreationTaskInfo, (AICreationTaskInfo) infiniProjectData3, (InfiniProjectData) 1));
                return true;
            }
            editPageSlideEffectMobModel.setAICreationProp(false);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("checkResourceValidity, videoPath: ");
            sb6.append((String) objectRef.element);
            sb6.append(", coverPath: ");
            sb6.append(strLIZIZ3);
            LIZJ(StringBuilderCache.release(sb6));
            AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL3 = C2268221DjV.LIZ().LJJLIL();
            Activity activityLIZ3 = LIZ(context);
            String strLIZIZ4 = draft.LIZIZ();
            String str2 = (String) objectRef.element;
            AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel();
            aICreationQueueServiceImplLJJLIL3.changeToNormalVideoDraftAndOpen(activityLIZ3, strLIZIZ4, str2, strLIZIZ3, "click_draft_entrance", aiCreationEditModel4 != null ? aiCreationEditModel4.getPublishModelId() : null);
            return true;
        }
        int mediaType = aiCreationQueueInfo.getMediaType();
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum = AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
        if (mediaType != aiGenerationTaskMediaEnum.getValue() || (((newPipelineData = aiCreationEditModel.getNewPipelineData()) == null || !Intrinsics.areEqual(newPipelineData.getCurrentNewPipeLine(), Boolean.TRUE)) && ((ugcLoraData2 = aiCreationEditModel.getUgcLoraData()) == null || !Intrinsics.areEqual(ugcLoraData2.isLoraUGC(), Boolean.TRUE)))) {
            if (aiCreationQueueInfo.getMediaType() != aiGenerationTaskMediaEnum.getValue() || (ugcLoraData = aiCreationEditModel.getUgcLoraData()) == null || !Intrinsics.areEqual(ugcLoraData.isLoraUGC(), Boolean.TRUE)) {
                C417920GKd.LIZJ("unsupported mediaType");
                return false;
            }
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 == null || orNull2.aiCreationQueueService() == null) {
                return false;
            }
            String strLIZIZ5 = LIZIZ(savePath);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(savePath);
            sb7.append("image_1.png");
            String strRelease = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("checkResourceValidity, 2 coverPath: ");
            sb8.append(strLIZIZ5);
            sb8.append(", effect: ");
            sb8.append(editPageSlideEffectMobModel.getEffect());
            sb8.append(", imagePath: ");
            sb8.append(strRelease);
            sb8.append(", isExist: ");
            sb8.append(FileUtils.LIZ(strRelease));
            LIZJ(StringBuilderCache.release(sb8));
            if (aICreationTaskInfo == null) {
                if (!FileUtils.LIZ(strRelease)) {
                    return false;
                }
                AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL4 = C2268221DjV.LIZ().LJJLIL();
                Activity activityLIZ4 = LIZ(context);
                String strLIZIZ6 = draft.LIZIZ();
                List<String> listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(strRelease);
                Effect effect6 = editPageSlideEffectMobModel.getEffect();
                if (effect6 == null) {
                    effect6 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                }
                AICreationEditModel aiCreationEditModel5 = editPageSlideEffectMobModel.getAiCreationEditModel();
                aICreationQueueServiceImplLJJLIL4.changeToMultiImagesDraftAndOpen(activityLIZ4, strLIZIZ6, listListOf2, strLIZIZ5, "click_draft_entrance", 6, effect6, aiCreationEditModel5 != null ? aiCreationEditModel5.getPublishModelId() : null);
                return true;
            }
            AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL5 = C2268221DjV.LIZ().LJJLIL();
            Activity activityLIZ5 = LIZ(context);
            String strLJJIII = draft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
            List<String> listEmptyList = aICreationTaskInfo.LJIIJJI;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Effect effect7 = aICreationTaskInfo.LJIIL;
            if (effect7 == null && (effect7 = editPageSlideEffectMobModel.getEffect()) == null) {
                effect7 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            }
            AICreationEditModel aiCreationEditModel6 = editPageSlideEffectMobModel.getAiCreationEditModel();
            boolean zChangeToMultiImagesDraftAndOpen = aICreationQueueServiceImplLJJLIL5.changeToMultiImagesDraftAndOpen(activityLIZ5, strLJJIII, listEmptyList, strLIZIZ5, "click_draft_entrance", 6, effect7, aiCreationEditModel6 != null ? aiCreationEditModel6.getPublishModelId() : null);
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("checkResourceValidity, 2 result: ");
            sb9.append(zChangeToMultiImagesDraftAndOpen);
            LIZJ(StringBuilderCache.release(sb9));
            return true;
        }
        IExternalService orNull3 = IExternalService.Companion.getOrNull();
        if (orNull3 == null || orNull3.aiCreationQueueService() == null) {
            return true;
        }
        String str3 = savePath + "image_1.png";
        String strLIZIZ7 = LIZIZ(savePath);
        LIZJ("checkResourceValidity, 1 coverPath: " + strLIZIZ7 + ", effect: " + editPageSlideEffectMobModel.getEffect() + ", imagePath: " + str3 + ", isExist: " + FileUtils.LIZ(str3));
        if (aICreationTaskInfo == null) {
            if (!FileUtils.LIZ(str3)) {
                return true;
            }
            AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL6 = C2268221DjV.LIZ().LJJLIL();
            Activity activityLIZ6 = LIZ(context);
            String strLIZIZ8 = draft.LIZIZ();
            List<String> listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(str3);
            Effect effect8 = editPageSlideEffectMobModel.getEffect();
            if (effect8 == null) {
                effect8 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            }
            AICreationEditModel aiCreationEditModel7 = editPageSlideEffectMobModel.getAiCreationEditModel();
            aICreationQueueServiceImplLJJLIL6.changeToMultiImagesDraftAndOpen(activityLIZ6, strLIZIZ8, listListOf3, strLIZIZ7, "click_draft_entrance", 6, effect8, aiCreationEditModel7 != null ? aiCreationEditModel7.getPublishModelId() : null);
            return true;
        }
        AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL7 = C2268221DjV.LIZ().LJJLIL();
        Activity activityLIZ7 = LIZ(context);
        String strLIZIZ9 = draft.LIZIZ();
        List<String> listListOf4 = aICreationTaskInfo.LJIIJJI;
        if (listListOf4 == null) {
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ3 = draft.LJJLIIIIJ();
            if ((infiniProjectDraftDataLJJLIIIIJ3 instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ3) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) != null) {
                str = draftDirFilePath;
            }
            listListOf4 = CollectionsKt__CollectionsJVMKt.listOf(str);
        }
        int aigcType = aICreationTaskInfo.getAigcType();
        Effect effect9 = aICreationTaskInfo.LJIIL;
        if (effect9 == null && (effect9 = editPageSlideEffectMobModel.getEffect()) == null) {
            effect9 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        }
        AICreationEditModel aiCreationEditModel8 = editPageSlideEffectMobModel.getAiCreationEditModel();
        LIZJ("checkResourceValidity, 1 result: " + aICreationQueueServiceImplLJJLIL7.changeToImagesDraftAndOpen(activityLIZ7, aICreationTaskInfo, strLIZIZ9, listListOf4, strLIZIZ7, "click_draft_entrance", aigcType, effect9, aiCreationEditModel8 != null ? aiCreationEditModel8.getPublishModelId() : null));
        return true;
    }

    public static void LIZJ(String str) {
        C1G59.LJII(C416440GEl.LIZIZ, "AICreationEffectRestoreHandler", str);
    }

    public static Activity LIZ(Context context) {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            return (Activity) context;
        }
        return validTopActivity;
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("cover.png");
        String strRelease = StringBuilderCache.release(sb);
        if (FileUtils.LIZ(strRelease)) {
            return strRelease;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("image_0.png");
        String strRelease2 = StringBuilderCache.release(sb2);
        if (FileUtils.LIZ(strRelease2)) {
            return strRelease2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("image_1.png");
        String strRelease3 = StringBuilderCache.release(sb3);
        if (FileUtils.LIZ(strRelease3)) {
            return strRelease3;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("reI.png");
        String strRelease4 = StringBuilderCache.release(sb4);
        if (FileUtils.LIZ(strRelease4)) {
            return strRelease4;
        }
        return "";
    }

    public C0GJB(CreationData creationData, DraftLoadFrom restoreFrom) {
        AICreationQueueInfo aiCreationQueueInfo;
        InfiniEditEffectData editPageEffectData;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(restoreFrom, "restoreFrom");
        this.LIZ = creationData;
        this.LIZIZ = restoreFrom;
        InfiniProjectData editorData = creationData.getEditorData();
        this.LIZJ = editorData;
        this.LIZLLL = CreationReviewerExtKt.LJJIIJ(creationData);
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) editorData.getPackData());
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null) ? new EditPageSlideEffectMobModel("", "", "", "", "", "", null, null, false, null, null, null, null, null, null, null, null, false, null, false, null, false, null, null) : editPageSlideEffectMobModel;
        this.LJ = editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
        this.LJFF = aiCreationEditModel;
        if (aiCreationEditModel != null) {
            aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo();
        } else {
            aiCreationQueueInfo = null;
        }
        this.LJI = aiCreationQueueInfo;
    }
}
